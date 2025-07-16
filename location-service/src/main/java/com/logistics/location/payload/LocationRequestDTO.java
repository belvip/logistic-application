package com.logistics.location.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocationRequestDTO(
        @NotBlank(message = "City must not be blank")
        String city,

        @NotBlank(message = "Zone must not be blank")
        String zone,

        boolean checkpointAvailable,

        @NotNull(message = "packageId must be provided")
        Long packageId
) {}
