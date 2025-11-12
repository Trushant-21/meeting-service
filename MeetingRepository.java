package com.example.meeting_service.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.meeting_service.entity.Meeting;


public interface MeetingRepository extends JpaRepository<Meeting, Integer> {
   

@Query("SELECT m FROM Meeting m WHERE m.room.roomId = :roomId AND " +
       "(:startTime < m.endTime AND :endTime > m.startTime)")

	

List<Meeting> findOverlappingMeetings(@Param("roomId") int roomId,
                                      @Param("startTime") LocalDateTime startTime,
                                      @Param("endTime") LocalDateTime endTime);

	List<Meeting> findByRoom_RoomIdAndStartTimeBetween(Long roomId, LocalDateTime start, LocalDateTime end);
}

