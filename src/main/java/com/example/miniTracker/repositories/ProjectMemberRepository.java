package com.example.miniTracker.repositories;

import com.example.miniTracker.entity.ProjectMember;
import com.example.miniTracker.entity.ProjectRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember,Long> {
   Optional<ProjectMember> findByProjectIdAndUserId(Long userId, Long projectId);
   boolean existsByProjectIdAndUserId(Long userId, Long projectId);
   List<ProjectMember> findByProjectId(Long projectId);
   long countByProjectIdAndRole(Long projectId, ProjectRole role);

   @EntityGraph(attributePaths = "project")
    Page<ProjectMember> findByUserId(Long userId, Pageable pageable);
}
