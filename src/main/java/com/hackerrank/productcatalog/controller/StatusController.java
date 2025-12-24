package com.hackerrank.productcatalog.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Map;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/status")
@Tag(name = "Health", description = "Health check endpoint")
public class StatusController {

    @Operation(summary = "Health check", description = "Check if the API is running and healthy. Returns the current status of the service.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Service is healthy and running", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = Map.class), examples = @ExampleObject(name = "Active status", value = "{\"status\": \"active\"}")))
    })
    @GetMapping
    public ResponseEntity<Map<String, String>> checkStatus() {
        log.info("Received request to check status");
        return ResponseEntity.ok(Map.of("status", "active"));
    }
}
