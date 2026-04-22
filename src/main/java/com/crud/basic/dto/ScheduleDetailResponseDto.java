package com.crud.basic.dto;

import java.time.LocalDateTime;

/**
 *  requestBody
 * {
 *     "id": 1,
 *     "name": "gygim"
 * }
 */
public class ScheduleDetailResponseDto {
    // 속성
    private Long id;
    private String name;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 생성자
    public ScheduleDetailResponseDto(Long id,
                                     String name,
                                     String title,
                                     String content,
                                     LocalDateTime createdAt,
                                     LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // 기능
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getTitle() {return  title;}
    public String getContent() {return  content;}
    public LocalDateTime getCreatedAt() {return  createdAt;}
    public LocalDateTime getUpdatedAt() {return  updatedAt;}
}
