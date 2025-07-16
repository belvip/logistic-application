package com.logistics.location.mapper;


import com.logistics.location.model.Location;
import com.logistics.location.payload.LocationRequestDTO;
import com.logistics.location.payload.LocationResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LocationMapper {
    Location toEntity(LocationRequestDTO dto);
    @Mapping(source = "packageId", target = "packageId")
    LocationResponseDTO toDto(Location loc);
}