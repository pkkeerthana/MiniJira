package com.example.miniTracker.DTOs;

import com.example.miniTracker.entity.ProjectRole;

import java.time.LocalDateTime;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        ProjectRole myRole,
        Long openTaskCount,
        LocalDateTime createdAt
) {
}
