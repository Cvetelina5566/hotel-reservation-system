package com.hotel.project.controller;

import com.hotel.project.entity.Room;
import com.hotel.project.repository.RoomRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms") 
public class RoomController {

    private final RoomRepository roomRepository;

    
    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // GET http://localhost:8080/api/rooms
    @GetMapping
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Добавяне на нова стая: POST http://localhost:8080/api/rooms
    @PostMapping
    public Room createRoom(@RequestBody Room room) {
        return roomRepository.save(room);
    }
}
