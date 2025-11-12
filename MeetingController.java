package com.example.meeting_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.meeting_service.entity.Meeting;
import com.example.meeting_service.service.MeetingService;

@RestController
@RequestMapping("/api/meetings")
public class MeetingController {
	
	private final MeetingService service;
	
	
	
	public MeetingController(MeetingService service) {
		
		this.service = service;
	}

	@PostMapping
	public Meeting scheduleMeeting(@RequestBody Meeting meeting)
	{
		return service.scheduleMeeting(meeting);
	}
	
	
	@GetMapping
	public List<Meeting> getAllMeetings() {
	    return service.getAllMeetings();
	}

	@GetMapping("{id}")
	public Meeting getMeeting(@PathVariable int id)
	{
		return service.getMeeting(id);
	}

}

