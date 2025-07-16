package com.logistics.location.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "locations")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Location {
    @Id
    private String locationId;
    private String city;
    private String zone;
    private boolean checkpointAvailable;
    private Long packageId;
}