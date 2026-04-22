package com.crud.basic.service;

import com.crud.basic.dto.*;
import com.crud.basic.entity.Schedule;
import com.crud.basic.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {
    // 속
    private final ScheduleRepository scheduleRepository;

    // 생
    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    // 기능
    /**
     * 회원 단건 조회 서비스
     * 0. 컨트롤러에서 데이터(memberId) 가져오기
     * 1. 조회 회원
     * 2. 데이터 준비(dto 만들 준비)
     * 3. 응답 Dto 만들기
     * 4. 응답 dto 반환
     */
    @Transactional(readOnly = true)
    public ScheduleDetailResponseDto getScheduleDetail(Long scheduleId) {
        // 1. 회원 조회 하기(id를 기준으로)
        Schedule foundSchedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("schedule not found"));

        // 2. 데이터 준비
        Long foundScheduleId = foundSchedule.getId();
        String foundScheduleName = foundSchedule.getName();
        String foundScheduleTitle = foundSchedule.getTitle();
        String foundSchedulecontent = foundSchedule.getContent();
        LocalDateTime foundScheduleCreatedAt = foundSchedule.getCreatedAt();
        LocalDateTime foundScheduleUpdatedAt = foundSchedule.getUpdatedAt();

        // 3. Dto 만들기
        ScheduleDetailResponseDto responseDto = new ScheduleDetailResponseDto(
                foundScheduleId,
                foundScheduleName,
                foundScheduleTitle,
                foundSchedulecontent,
                foundScheduleCreatedAt,
                foundScheduleUpdatedAt);

        // 4. 반환
        return responseDto;
    }

    /**
     * 회원 목록 조회 서비스
     * 1. 조회하기
     * 2. Dto 만들기
     * 3. dto 변환
     * 4. 반환
     */
    /**
     * API 명세 responseBody
     * {
     *     "memberList": [
     *          {
     *              "id": 1,
     *              "name": "gygim"
     *          }, {
     *              "id": 2,
     *              "name": "예진1"
     *          }
     *     ]
     * }
     *
     */
    @Transactional(readOnly = true)
    public ScheduleListResponseDto getScheduleList() {
        // 1. 회원 목록 조회
        List<Schedule> scheduleList = scheduleRepository.findAll();


        // 2. Dto 만들기

        List<ScheduleListResponseDto.ScheduleDto> scheduleDtoList = scheduleList.stream()
                .map(schedule -> new ScheduleListResponseDto.ScheduleDto(
                        schedule.getId(),
                        schedule.getName(),
                        schedule.getTitle(),
                        schedule.getContent(),
                        schedule.getCreatedAt(),
                        schedule.getUpdatedAt()))
                .collect(Collectors.toList());

//        // 2-1. entity -> 내부 dto 로 변환
//        List<MemberDto> memberDtoList = new ArrayList<>();
//        for (Member member : memberList) {
//            // 2-2. 데이터 준비
//            Long memberId = member.getId();
//            String memberName = member.getName();
//
//            // 2-3. 내부 dto 만들기
//            MemberDto memberDto = new MemberDto(memberId, memberName);
//
//            // 2-4. 내부 dto list 로 모아주기
//            memberDtoList.add(memberDto);
//        }

        // 3. 외부 dto 생성부분
        ScheduleListResponseDto responseDto = new ScheduleListResponseDto(scheduleDtoList);

        // 4. 반환
        return responseDto;
    }

    /**
     * 회원 생성 서비스
     * 0. 컨트롤러에서 데이터 받아오기
     * 1. 데이터 준비(저장준비)
     * 2. 엔티티 만들기
     * 3. 저장
     * 4. 저장된 엔티티 반환받기
     * 5. 데이터 준비(dto 만들)
     * 6. 응답 dto 만들기
     * 7. 반환~ 응답
     */
    /** responseBody
     * {
     *     "id": 1,
     *     "name": "gygim"
     * }
     */
    @Transactional
    public ScheduleCreateResponseDto createSchedule(ScheduleCreateRequestDto requestDto) {

        // 1. 데이터 준비
        String newScheduleName = requestDto.getName();

        // 2. 엔티티 만들기
        Schedule newSchedule = new Schedule(newScheduleName);

        // 3. 저장 & 4. 저장된 엔티티 반환받기
        Schedule savedSchedule = scheduleRepository.save(newSchedule);

        // 5. 데이터 준비(dto 만들) id, name
        Long savedScheduleId = savedSchedule.getId();
        String savedScheduleName = savedSchedule.getName();
        String savedScheduleTitle = savedSchedule.getName();
        String savedScheduleContent = savedSchedule.getContent();
        LocalDateTime savedScheduleCreatedAt = savedSchedule.getCreatedAt();
        LocalDateTime savedScheduleUpdatedAt = savedSchedule.getUpdatedAt();

        // 6. 응답 dto 만들기
        ScheduleCreateResponseDto responseDto = new ScheduleCreateResponseDto(
                savedScheduleId,
                savedScheduleName,
                savedScheduleTitle,
                savedScheduleContent,
                savedScheduleCreatedAt,
                savedScheduleUpdatedAt
        );

        // 7. 반환
        return responseDto;
    }

    /**
     * 일정 수정 서비스
     * 0. 컨트롤러에서 데이터 받아오기
     * 1. 데이터 준비
     * 2.
     */

    @Transactional
    public ScheduleUpdateResponseDto updateSchedule(ScheduleUpdateRequestDto requestDto, Long scheduleId) {
        //1. 데이터 준비
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 일정입니다.")
        );

        schedule.update(request.getContents());
    }

}
