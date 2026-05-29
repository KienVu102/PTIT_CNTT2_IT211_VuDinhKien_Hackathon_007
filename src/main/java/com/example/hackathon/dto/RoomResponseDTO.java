package com.example.hackathon.dto;

import com.example.hackathon.entities.RoomStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponseDTO {

    private Long id;
    private String roomNumber;
    private String roomType;
    private Double pricePerNight;
    private RoomStatus status;
}
