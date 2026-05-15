package com.mstftrgt.hotelreservationsystem.readmodel;

import com.mstftrgt.hotelreservationsystem.model.Room;
import lombok.Builder;
import java.util.UUID;


@Builder
public record RoomReadModel(
        UUID id,
        UUID roomTypeId,
        String roomNumber
) {
        Objects.requireNonNull(roomNumber, "roomNumber cannot be null");
        Objects.requireNonNull(roomTypeId, "roomTypeId cannot be null");
        Objects.requireNonNull(id, "id cannot be null");

    public static RoomReadModel from(Room room) {
        return RoomReadModel.builder()
                .id(room.getId())
                .roomTypeId(room.getRoomTypeId())
                .roomNumber(room.getRoomNumber())
                .build();
    }

}
