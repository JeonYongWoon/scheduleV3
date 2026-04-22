package com.crud.basic.dto;

/**
 * name
 */
public class ScheduleCreateRequestDto {

    // 속성
    private String name;
    private String title;
    private String content;

    // 생성자
    public ScheduleCreateRequestDto(String name, String title, String content) {
        this.name = name;
        this.title = title;
        this.content = content;
    }

    // 기능
    public String getName() {
        return name;
    }
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }


}
