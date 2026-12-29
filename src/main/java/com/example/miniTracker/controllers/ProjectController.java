package com.example.miniTracker.controllers;

import com.example.miniTracker.DTOs.CreateProjectRequest;
import com.example.miniTracker.DTOs.PageResponse;
import com.example.miniTracker.DTOs.ProjectResponse;
import com.example.miniTracker.services.ProjectService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService service;

    public ProjectController(ProjectService projectService){
        this.service = projectService;
    }

    @GetMapping
    public PageResponse<ProjectResponse> list(
            @RequestHeader("X-User-Id") Long userId,
            @PageableDefault(size=100, sort="project.name") Pageable pageable
            ) {
        return service.listMine(userId,pageable);
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> create(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody CreateProjectRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(userId, req));
    }

    @GetMapping("/{id}")
    public ProjectResponse get(@RequestHeader("X-User-Id") Long userId, @PathVariable Long id){
        return service.get(userId, id);
    }

}
