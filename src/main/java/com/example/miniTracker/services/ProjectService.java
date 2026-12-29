package com.example.miniTracker.services;

import com.example.miniTracker.DTOs.CreateProjectRequest;
import com.example.miniTracker.DTOs.PageResponse;
import com.example.miniTracker.DTOs.ProjectResponse;
import com.example.miniTracker.entity.*;
import com.example.miniTracker.exceptions.ForbiddenException;
import com.example.miniTracker.exceptions.ResourceNotFoundException;
import com.example.miniTracker.repositories.ProjectMemberRepository;
import com.example.miniTracker.repositories.ProjectRepository;
import com.example.miniTracker.repositories.TaskRepository;
import com.example.miniTracker.repositories.UserRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ProjectService {
   private final ProjectRepository projects;
   private final ProjectMemberRepository members;
   private final UserRepository users;
   private final TaskRepository tasks;

   public ProjectService(ProjectRepository projects, ProjectMemberRepository members,
                         UserRepository users, TaskRepository tasks){
       this.projects = projects;
       this.members = members;
       this.users = users;
       this.tasks = tasks;
   }

   @Transactional
   public ProjectResponse create(Long userId, CreateProjectRequest req){
       User user = users.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found"));

       Project project = new Project();
       project.setName(req.name().trim());
       project.setDescription(req.description());
       project.setCreatedAt(LocalDateTime.now());
       projects.save(project);

       ProjectMember owner = new ProjectMember();
       owner.setProject(project);
       owner.setUser(user);
       owner.setRole(ProjectRole.OWNER);
       owner.setJoinedAt(LocalDateTime.now());
       members.save(owner);

       return toResponse(project, ProjectRole.OWNER);
   }

   @Transactional
   public PageResponse<ProjectResponse> listMine(Long userId, Pageable pageable){
       return PageResponse.of(members.findByUserId(userId, pageable).map(m -> toResponse(
               m.getProject(), m.getRole()
       )));
   }

   @Transactional(readOnly = true)
   public ProjectResponse get(Long userId, Long projectId){
       ProjectMember m = requireMember(userId,projectId);
       return toResponse(m.getProject(),m.getRole());
   }

   public ProjectMember requireMember(Long userId, Long projectId){
       if(!projects.existsById(projectId)){
           throw new ResourceNotFoundException("Project Not found");
       }
       return members.findByProjectIdAndUserId(userId,projectId).orElseThrow(()-> new ForbiddenException("You are not a member of this project"));
   }

   private ProjectResponse toResponse(Project p, ProjectRole role) {
        long open = tasks.countByProjectIdAndStatusNot(p.getId(), TaskStatus.DONE);
        return new ProjectResponse(p.getId(), p.getName(), p.getDescription(), role, open, p.getCreatedAt());
    }
}
