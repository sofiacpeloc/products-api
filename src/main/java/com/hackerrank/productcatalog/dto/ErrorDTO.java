package com.hackerrank.productcatalog.dto;

import java.time.Instant;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "RFC 7807 Problem Details for HTTP APIs - Error response format")
public class ErrorDTO {

    @Schema(description = "A URI reference that identifies the problem type", example = "/errors/not-found")
    private String type;

    @Schema(description = "A short, human-readable summary of the problem type", example = "Not Found")
    private String title;

    @Schema(description = "The HTTP status code", example = "404")
    private int status;

    @Schema(description = "A human-readable explanation specific to this occurrence of the problem", example = "Product with id 1 not found")
    private String detail;

    @Schema(description = "A URI reference that identifies the specific occurrence of the problem", example = "/products/1")
    private String instance;

    @Schema(description = "Timestamp when the error occurred", example = "2025-12-22T23:14:49.771Z")
    private Instant timestamp;

    @Schema(description = "Additional error details (optional)", example = "{}", nullable = true)
    private Map<String, Object> errors;
}
