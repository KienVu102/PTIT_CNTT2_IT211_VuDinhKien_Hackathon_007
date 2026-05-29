package com.example.hackathon.service;

import com.example.hackathon.dto.RoomRequestDTO;
import com.example.hackathon.dto.RoomResponseDTO;
import com.example.hackathon.entities.Room;
import com.example.hackathon.entities.RoomStatus;
import com.example.hackathon.exception.RoomNotFoundException;
import com.example.hackathon.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<RoomResponseDTO> getAllRooms() {
        return roomRepository.findAll().stream()
                .filter(room -> !room.getIsDeleted())
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public RoomResponseDTO createRoom(RoomRequestDTO roomRequestDTO) {
        Room room = new Room();
        room.setRoomNumber(roomRequestDTO.getRoomNumber());
        room.setRoomType(roomRequestDTO.getRoomType());
        room.setPricePerNight(roomRequestDTO.getPricePerNight());
        room.setStatus(roomRequestDTO.getStatus() != null ? roomRequestDTO.getStatus() : RoomStatus.AVAILABLE);
        room.setIsDeleted(false);
        
        Room savedRoom = roomRepository.save(room);
        return mapToResponseDTO(savedRoom);
    }

    public RoomResponseDTO updateRoom(Long id, RoomRequestDTO roomRequestDTO) {
        Room room = roomRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RoomNotFoundException("Không tìm thấy phòng với id: " + id));
        
        room.setRoomNumber(roomRequestDTO.getRoomNumber());
        room.setRoomType(roomRequestDTO.getRoomType());
        room.setPricePerNight(roomRequestDTO.getPricePerNight());
        room.setStatus(roomRequestDTO.getStatus() != null ? roomRequestDTO.getStatus() : room.getStatus());
        
        Room updatedRoom = roomRepository.save(room);
        return mapToResponseDTO(updatedRoom);
    }

    @Transactional
    public RoomResponseDTO partialUpdateRoom(Long id, RoomRequestDTO roomRequestDTO) {
        Room room = roomRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RoomNotFoundException("Không tìm thấy phòng với id: " + id));
        
        if (roomRequestDTO.getRoomNumber() != null) {
            room.setRoomNumber(roomRequestDTO.getRoomNumber());
        }
        if (roomRequestDTO.getRoomType() != null) {
            room.setRoomType(roomRequestDTO.getRoomType());
        }
        if (roomRequestDTO.getPricePerNight() != null) {
            room.setPricePerNight(roomRequestDTO.getPricePerNight());
        }
        if (roomRequestDTO.getStatus() != null) {
            room.setStatus(roomRequestDTO.getStatus());
        }
        
        Room updatedRoom = roomRepository.save(room);
        return mapToResponseDTO(updatedRoom);
    }

    @Transactional
    public void deleteRoom(Long id) {
        Room room = roomRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RoomNotFoundException("Không tìm thấy phòng với id: " + id));
        
        room.setIsDeleted(true);
        roomRepository.save(room);
    }

    private RoomResponseDTO mapToResponseDTO(Room room) {
        return new RoomResponseDTO(
                room.getId(),
                room.getRoomNumber(),
                room.getRoomType(),
                room.getPricePerNight(),
                room.getStatus()
        );
    }
}
