package com.example.meeting_service.entity;



import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import org.hibernate.annotations.processing.Pattern;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int userId;  // Changed to int

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role; // Enum: GUEST, EMPLOYEE, ADMIN

    @Column(length = 10, nullable = false)
   
    private String phoneNumber; // 10-digit phone number

    // ✅ Relationship with MeetingRoom
    @OneToMany(mappedBy = "bookedBy", cascade = CascadeType.ALL)
    private List<MeetingRoom> bookedRooms;

    // ✅ Relationship with Meeting
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Meeting> meetings;
}
