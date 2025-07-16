package com.logistics.location.service;

import com.logistics.location.payload.LocationRequestDTO;
import com.logistics.location.payload.LocationResponseDTO;

public interface LocationService {
    LocationResponseDTO createLocation(LocationRequestDTO dto, Long packageId);
}
