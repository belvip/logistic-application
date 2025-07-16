package com.logistics.location.service.impl;

import com.example.demo.exceptions.ResourceNotFoundException;
import com.logistics.location.client.PackageServiceClient;
import com.logistics.location.mapper.LocationMapper;
import com.logistics.location.model.Location;
import com.logistics.location.payload.LocationRequestDTO;
import com.logistics.location.payload.LocationResponseDTO;
import com.logistics.location.repository.LocationRepository;
import com.logistics.location.service.LocationService;
import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {
    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;
    private final PackageServiceClient pkgClient;
    @Transactional
    @Override
    public LocationResponseDTO createLocation(LocationRequestDTO dto, Long packageId) {
        // 1. Vérification de l'existence du package
        try {
            pkgClient.getPackageById(packageId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    String.format("Package not found with id: %d", packageId)
            );
        }

        // 2. Mappage du DTO vers l'entité Mongo
        Location entity = locationMapper.toEntity(dto);
        entity.setPackageId(packageId);

        // 3. Persistance dans MongoDB
        Location saved = locationRepository.save(entity);

        // 4. Conversion de l'entité retournée à un DTO
        return locationMapper.toDto(saved);
    }
}
