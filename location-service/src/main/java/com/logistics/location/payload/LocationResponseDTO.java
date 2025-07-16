package com.logistics.location.payload;

public record LocationResponseDTO(
        String locationId,
        String city,
        String zone,
        boolean checkpointAvailable,
        Long packageId
) {}
