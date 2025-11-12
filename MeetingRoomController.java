package com.example.meeting_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.meeting_service.entity.MeetingRoom;
import com.example.meeting_service.service.MeetingRoomService;

@RestController
@RequestMapping("/api/rooms")
public class MeetingRoomController {
	
	private final MeetingRoomService service;

	public MeetingRoomController(MeetingRoomService service) {
		
		this.service = service;
	}
	
	@PostMapping
	public MeetingRoom createRoom(@RequestBody MeetingRoom room)
	{
		return service.createRoom(room);
	}
	
	@GetMapping
	public List<MeetingRoom> getAllRooms()
	{
		return service.getAllRooms();
	}
	
	@DeleteMapping("/{id}")
	public void deleteRoom(@PathVariable int id)
	{
		service.deleteRoom(id);
	}
	
	
	

}
