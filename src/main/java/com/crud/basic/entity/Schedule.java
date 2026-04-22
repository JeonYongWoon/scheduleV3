package com.crud.basic.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * 테이블을 표현하는 클래스 -> 엔티티
 */
@Entity // 너 엔티티 해!
@Table(name = "schedules") // 너의 테이블이름은 members 야
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 150)
    private String content;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Column(nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private Boolean isDeleted = false;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // JPA 가 사용하는 생성자
    protected Schedule() {}


    // 생성자 - 개발자용
    public Schedule(String name) {
        this.name = name;
    }

    // 기능
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getTitle() {return title;}
    public String getContent() {return content;}
    public LocalDateTime getCreatedAt() {return createdAt;}
    public LocalDateTime getUpdatedAt() {return updatedAt;}

}
