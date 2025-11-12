package com.example.meeting_service.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "meeting_room",
       uniqueConstraints = @UniqueConstraint(name = "uq_room_name", columnNames = "room_name"))
public class MeetingRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long roomId;

    @NotBlank
    @Column(name = "room_name", nullable = false, length = 100)
    private String roomName;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "amenities", length = 500)
    private String amenities;

    @Column(name = "is_available", nullable = false)
    private boolean isAvailable = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    // If this maps to an Outlook/Exchange room resource mailbox
    @Column(name = "exchange_email", length = 200)
    private String exchangeEmail;

    @Column(name = "image_url", length = 500)
    private String imageUrl;
}

//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@Table(name = "meeting_room")
//public class MeetingRoom {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "room_id")
//    private int roomId; 
//
//    private String roomName;
//
//    private String location;
//
//    private String amenities;
//
//    private boolean isAvailable = true;
//
//    private LocalDateTime createdAt = LocalDateTime.now();
//    
//
//    // ✅ Relationship with User (who booked the room)
//      @ManyToOne
//      @JoinColumn(name = "booked_by_user_id", referencedColumnName = "user_id")
//      private User bookedBy;
//
//
//    @Column(name = "image_url")
//     private String imageUrl;
//    
//    
//    public String getImageUrl() {
//		return imageUrl;
//	}
//
//	public void setImageUrl(String imageUrl) {
//		this.imageUrl = imageUrl;
//	}
//
//	public int getRoomId() {
//		return roomId;
//	}
//
//	public void setRoomId(int roomId) {
//		this.roomId = roomId;
//	}
//
//	public String getRoomName() {
//		return roomName;
//	}
//
//	public void setRoomName(String roomName) {
//		this.roomName = roomName;
//	}
//
//	public String getLocation() {
//		return location;
//	}
//
//	public void setLocation(String location) {
//		this.location = location;
//	}
//
//	public String getAmenities() {
//		return amenities;
//	}
//
//	public void setAmenities(String amenities) {
//		this.amenities = amenities;
//	}
//
//	public boolean isAvailable() {
//		return isAvailable;
//	}
//
//	public void setAvailable(boolean isAvailable) {
//		this.isAvailable = isAvailable;
//	}
//
//	public LocalDateTime getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}
//    
//	
//    
//}
//
