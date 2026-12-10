package io.github.gracegrc.controlmappingapi.domain.model.dto;

import io.github.gracegrc.controlmappingapi.domain.model.entity.ReviewStatus;
import java.time.Instant;
import java.util.UUID;

public record ControlMappingResponseDto(
		UUID id,
		UUID requirementId,
		UUID controlId,
		String rationale,
		ReviewStatus status,
		Instant createdAt,
		String createdBy,
		String reviewedBy,
		Instant reviewedAt,
		String reviewComment) {
}
