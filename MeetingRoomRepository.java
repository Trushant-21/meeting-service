package com.example.meeting_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.meeting_service.entity.MeetingRoom;

public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, Integer>{

}
