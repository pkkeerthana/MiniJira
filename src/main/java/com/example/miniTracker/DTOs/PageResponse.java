package com.example.miniTracker.DTOs;

import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse<T>(
        List<T> content,
        long totalElements,
        int totalPages,
        int number
) {
    public static <T> PageResponse<T> of(Page<T> p){
        return new PageResponse<>(p.getContent(), p.getTotalElements(),p.getTotalPages(), p.getNumber());
    }
}
