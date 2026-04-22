package com.crud.basic.controller;

import com.crud.basic.dto.*;
import com.crud.basic.service.ScheduleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
    // 속성
    private final ScheduleService scheduleService;

    // 생성자
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    // 기능 - CRUD

    /**
     * 회원 단건 조회 API
     * 0. 클라이언트에게 데이터(memberId) 받아오기
     * 1. 서비스한테 처리(회원 단건 조회 처리) 부탁해요
     * 2. 처리결과 받기
     * 3. 예쁘게 응답 만들기
     * 4. 반환
     */
    @GetMapping("/{scheduleId}")
    public ResponseEntity<ScheduleDetailResponseDto> getScheduleDetailAPI(@PathVariable("scheduleId") Long scheduleId) {

        // 1. 서비스한테 처리 부탁 & 2. 처리 결과 받기
        ScheduleDetailResponseDto responseDto = scheduleService.getScheduleDetail(scheduleId);

        // 3. 멋진 응답만들기
        ResponseEntity<ScheduleDetailResponseDto> response =  new ResponseEntity<>(responseDto, HttpStatus.OK);

        // 4. 반환
        return response;
    }


    /**
     * 회원 생성 API
     * 0. 클라이언트에게 데이터를 전달받기
     * 1. 서비스한테 회원 생성 처리 부탁
     * 2. 처리 결과 받기
     * 3. 멋진 반환 객체 만들기
     * 4. 반환
     */
    @PostMapping
    public ResponseEntity<ScheduleCreateResponseDto> createScheduleAPI(@RequestBody ScheduleCreateRequestDto requestDto) {

        // 1. 서비스한테 회원 생성 처리 부탁, 2. 처리 결과 받기
        ScheduleCreateResponseDto responseDto = scheduleService.createSchedule(requestDto);

        // 3. 멋진 반환 객체 만들기
        ResponseEntity<ScheduleCreateResponseDto> response = new ResponseEntity<>(responseDto, HttpStatus.CREATED);

        // 4. 멋지게 반환
        return response;
    }

    /**
     * 회원 목록 조회 API
     * 1. 서비스한테 로직 처리 부탁하기
     * 2. 결과 반환 받기
     * 3. 멋진 응답 객체 만들기
     *
     */
    @GetMapping
    public ResponseEntity<ScheduleListResponseDto> getScheduleListAPI() {
        // 1. 서비스한테 로직 처리 & 2. 결과 반환 받기
        ScheduleListResponseDto responseDto = scheduleService.getScheduleList();

        // 2. 멋진 응답 객체 만들기
        ResponseEntity<ScheduleListResponseDto> response = new ResponseEntity<>(responseDto, HttpStatus.OK);

        // 3. 반환
        return response;
    }

    /**
     * 일정 수정 API
     * 0. 클라이언트에게 데이터 전달받기
     * 1. 서비스에게 로직 처리 부탁하기
     * 2. 결과 반환 받기
     * 3. 멋진 응답 객체 만들기
     */
    @PutMapping("/{scheduleId}")
    public ResponseEntity<ScheduleUpdateResponseDto> updateScheduleAPI(
            @RequestBody ScheduleUpdateRequestDto requestDto,
            @PathVariable Long scheduleId) {
//        //1. 서비스에게 처리 부탁
//        ScheduleUpdateResponseDto responseDto = scheduleService.updateSchedule(requestDto);
//
//        //2. 결과 반환 받기
//        ResponseEntity<ScheduleUpdateResponseDto> response = new ResponseEntity<>(responseDto, HttpStatus.OK);
//
//
//        return response;
        return ResponseEntity.status(HttpStatus.OK).body(scheduleService.updateSchedule(requestDto, scheduleId));
    }



    /**
     * 일정 삭제 API
     * 0. 클라이언트에게 데이터 전달받기
     * 1. 서비스한테 로직 처리 부탁하기
     * 2. 멋진 응답 객체 만들기
     */
}
