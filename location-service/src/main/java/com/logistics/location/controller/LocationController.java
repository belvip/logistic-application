package com.logistics.location.controller;

import com.logistics.location.payload.LocationRequestDTO;
import com.logistics.location.payload.LocationResponseDTO;
import com.logistics.location.service.LocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/locations")
@Tag(name = "Location Service", description = "Endpoints for storing and retrieving package checkpoint locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @PostMapping("/{packageId}")
    @Operation(summary = "Create a new location checkpoint", description = "Creates a location entry linked to a package ID")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Location successfully created"),
        @ApiResponse(responseCode = "404", description = "Package not found"),
        @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<LocationResponseDTO> createLocation(
            @Parameter(description = "ID of the existing package", required = true)
            @PathVariable Long packageId,
            @Valid @RequestBody LocationRequestDTO dto
    ) {
        LocationResponseDTO response = locationService.createLocation(dto, packageId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

//    @GetMapping("/{locationId}")
//    @Operation(summary = "Get location by ID", description = "Returns the stored location document by its ID")
//    @ApiResponses({
//        @ApiResponse(responseCode = "200", description = "Location found and returned"),
//        @ApiResponse(responseCode = "404", description = "Location not found")
//    })
//    public ResponseEntity<LocationResponseDTO> getLocation(
//            @Parameter(description = "ID of the location", required = true)
//            @PathVariable String locationId
//    ) {
//        LocationResponseDTO response = locationService.getLocationById(locationId);
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/package/{packageId}")
//    @Operation(summary = "List locations by package", description = "Retrieve all location checkpoints linked to a specific package")
//    @ApiResponses({
//        @ApiResponse(responseCode = "200", description = "List of locations returned"),
//        @ApiResponse(responseCode = "404", description = "No locations found for that package")
//    })
//    public ResponseEntity<List<LocationResponseDTO>> getLocationsByPackage(
//            @Parameter(description = "Existing package ID", required = true)
//            @PathVariable Long packageId
//    ) {
//        List<LocationResponseDTO> list = locationService.getLocationsByPackage(packageId);
//        return ResponseEntity.ok(list);
//    }
}
