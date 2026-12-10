package io.github.gracegrc.controlmappingapi.domain.mapper;

import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingResponseDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingReviewRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingUpdateRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.entity.ControlMappingEntity;
import io.github.gracegrc.controlmappingapi.domain.model.entity.ReviewStatus;
import java.time.Instant;

public final class ControlMappingMapper {

	private ControlMappingMapper() {
	}

	public static ControlMappingEntity toEntity(ControlMappingRequestDto request, ReviewStatus status,
			Instant createdAt) {
		return new ControlMappingEntity(null, request.requirementId(), request.controlId(), request.rationale(),
				status, createdAt, request.createdBy(), null, null, null);
	}

	public static ControlMappingEntity toEntity(ControlMappingEntity existing, ControlMappingUpdateRequestDto request) {
		return new ControlMappingEntity(existing.id(), existing.requirementId(), existing.controlId(),
				request.rationale(), existing.status(), existing.createdAt(), existing.createdBy(),
				existing.reviewedBy(), existing.reviewedAt(), existing.reviewComment());
	}

	public static ControlMappingEntity toEntity(ControlMappingEntity existing, ControlMappingReviewRequestDto request,
			Instant reviewedAt) {
		return new ControlMappingEntity(existing.id(), existing.requirementId(), existing.controlId(),
				existing.rationale(), request.status(), existing.createdAt(), existing.createdBy(),
				request.reviewedBy(), reviewedAt, request.comment());
	}

	public static ControlMappingResponseDto toResponseDto(ControlMappingEntity entity) {
		return new ControlMappingResponseDto(entity.id(), entity.requirementId(), entity.controlId(),
				entity.rationale(), entity.status(), entity.createdAt(), entity.createdBy(), entity.reviewedBy(),
				entity.reviewedAt(), entity.reviewComment());
	}

}
