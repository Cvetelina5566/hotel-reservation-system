package com.hotel.project.repository;

import com.hotel.project.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    //findAll(), save(), deleteById()
}
