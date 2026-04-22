package com.crud.basic.dto;

public class ScheduleUpdateRequestDto {
    //속성
    private final String title;
    private final String content;

    //생성자
    public ScheduleUpdateRequestDto(String title, String content) {
        this.title = title;
        this.content = content;
    }


    //기능
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
}
