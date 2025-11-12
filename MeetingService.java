package com.example.meeting_service.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.meeting_service.entity.Meeting;
import com.example.meeting_service.entity.MeetingRoom;
import com.example.meeting_service.repository.MeetingRepository;
import com.example.meeting_service.repository.MeetingRoomRepository;

@Service
public class MeetingService {

	private final MeetingRepository meetingRepo;
	
	private final MeetingRoomRepository roomRepo;

	public MeetingService(MeetingRepository meetingRepo, MeetingRoomRepository roomRepo) {
		
		this.meetingRepo = meetingRepo;
		this.roomRepo = roomRepo;
	}
 
	public Meeting scheduleMeeting(Meeting meeting) {
	    MeetingRoom room = roomRepo.findById(meeting.getRoom().getRoomId())
	            .orElseThrow(() -> new RuntimeException("Room not found"));

	    List<Meeting> overlapping = meetingRepo.findOverlappingMeetings(
	            room.getRoomId(), meeting.getStartTime(), meeting.getEndTime());

	    if (!overlapping.isEmpty()) {
	        throw new RuntimeException("Room is already booked in this time range");
	    }

	    return meetingRepo.save(meeting);
	}

	public Meeting getMeeting(int id)
	{
		return meetingRepo.findById(id).orElseThrow(()->new RuntimeException("Meeting not found"));
	}

public List<Meeting> getAllMeetings() {
    return meetingRepo.findAll();
}

	
	
}