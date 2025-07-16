package com.logistics.location.client;


import com.logistics.location.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "package-service",
    url = "${package.service.url}",
    configuration = FeignConfig.class
)
public interface PackageServiceClient {
    @GetMapping("${api.prefix}/packages/{id}")
    com.example.demo.payload.PackageResponseDTO getPackageById(@PathVariable("id") Long id);
}