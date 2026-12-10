package io.github.gracegrc.controlmappingapi.domain.model.dto;

import io.github.gracegrc.controlmappingapi.domain.model.entity.ReviewStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record ControlMappingRequestDto(
		@NotNull UUID requirementId,
		@NotNull UUID controlId,
		String rationale,
		ReviewStatus status,
		@NotBlank @Size(max = 255) String createdBy) {
}
