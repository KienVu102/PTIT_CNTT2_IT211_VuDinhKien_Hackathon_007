package com.example.hackathon.dto;

import com.example.hackathon.entities.RoomStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequestDTO {

    @NotBlank(message = "Số phòng không được để trống")
    private String roomNumber;

    @NotBlank(message = "Loại phòng ko được để trống")
    private String roomType;

    @DecimalMin(value = "0.01", message = "Giá phòng phải lớn hơn 0")
    private Double pricePerNight;

    private RoomStatus status;
}
