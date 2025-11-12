package com.example.meeting_service.service;


import com.example.meeting_service.entity.MeetingRoom;
import com.example.meeting_service.repository.MeetingRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetingRoomService {

    private final MeetingRoomRepository repo;

    public MeetingRoomService(MeetingRoomRepository repo) {
        this.repo = repo;
    }

    // Create a new meeting room
    public MeetingRoom createRoom(MeetingRoom room) {
        return repo.save(room);
    }

    // Get all meeting rooms
    public List<MeetingRoom> getAllRooms() {
        return repo.findAll();
    }

    // Delete a meeting room by ID
    public void deleteRoom(int id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Room not found with ID: " + id);
        }
        repo.deleteById(id);
    }

    // Optional: Update meeting room details
    public MeetingRoom updateRoom(int id, MeetingRoom roomDetails) {
        MeetingRoom room = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with ID: " + id));

        room.setRoomName(roomDetails.getRoomName());
        room.setLocation(roomDetails.getLocation());
        room.setAmenities(roomDetails.getAmenities());
        room.setAvailable(roomDetails.isAvailable());
        room.setImageUrl(roomDetails.getImageUrl());

        return repo.save(room);
    }
}