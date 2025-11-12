package com.example.meeting_service.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "meeting",
       indexes = {
         @Index(name = "idx_meeting_room_start", columnList = "room_id,start_time"),
         @Index(name = "idx_meeting_user_start", columnList = "user_id,start_time")
       })
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meeting_id")
    private Long meetingId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;

    @NotBlank
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    // Store in UTC to avoid timezone bugs; validate start < end in service layer
    @NotNull
    @Column(name = "start_time", nullable = false)
    private OffsetDateTime startTime;

    @NotNull
    @Column(name = "end_time", nullable = false)
    private OffsetDateTime endTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private MeetingRoom room;

    // Microsoft Graph event linkage
    @Column(name = "graph_event_id", length = 128, unique = true)
    private String graphEventId;

    @Column(name = "ical_uid", length = 256)
    private String iCalUid;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}







//
//import java.time.LocalDateTime;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@Table(name = "meeting")
//public class Meeting {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int meetingId;
//    
//
//    // ✅ Link to User
//    @ManyToOne
//    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
//    private User user;
//
//
//    private String title;
//
//    private LocalDateTime startTime;
//
//    private LocalDateTime endTime;
//
//    @ManyToOne
//    @JoinColumn(name = "room_id", nullable = false)
//    private MeetingRoom room; // ✅ Proper mapping
//    
//    
//
//	public MeetingRoom getRoom() {
//		return room;
//	}
//
//	public void setRoom(MeetingRoom room) {
//		this.room = room;
//	}
//
//	public LocalDateTime getStartTime() {
//		return startTime;
//	}
//
//	public void setStartTime(LocalDateTime startTime) {
//		this.startTime = startTime;
//	}
//
//	public LocalDateTime getEndTime() {
//		return endTime;
//	}
//
//	public void setEndTime(LocalDateTime endTime) {
//		this.endTime = endTime;
//	}
//	
//	
//    
//    
//}
//
