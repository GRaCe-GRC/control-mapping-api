package io.github.gracegrc.controlmappingapi.domain.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingResponseDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingReviewRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.dto.ControlMappingUpdateRequestDto;
import io.github.gracegrc.controlmappingapi.domain.model.entity.ControlMappingEntity;
import io.github.gracegrc.controlmappingapi.domain.model.entity.ReviewStatus;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class ControlMappingMapperTest {

	private static final UUID ID = UUID.fromString("4e5f6a7b-8c9d-4e0f-a1b2-c3d4e5f6a7b8");

	private static final UUID REQUIREMENT_ID = UUID.fromString("1a2b3c4d-5e6f-4a7b-8c9d-0e1f2a3b4c5d");

	private static final UUID CONTROL_ID = UUID.fromString("7c3d2e1f-0a9b-4c8d-8e7f-6a5b4c3d2e1f");

	private static final Instant CREATED_AT = Instant.parse("2026-10-01T10:15:30Z");

	@Test
	void toEntityFromRequestHasNoIdAndUsesTheGivenStatusAndCreatedAt() {
		ControlMappingRequestDto request = new ControlMappingRequestDto(REQUIREMENT_ID, CONTROL_ID,
				"Covers account reviews.", ReviewStatus.PENDING, "admin-console");

		ControlMappingEntity entity = ControlMappingMapper.toEntity(request, ReviewStatus.PENDING, CREATED_AT);

		assertThat(entity).isEqualTo(new ControlMappingEntity(null, REQUIREMENT_ID, CONTROL_ID,
				"Covers account reviews.", ReviewStatus.PENDING, CREATED_AT, "admin-console", null, null, null));
	}

	@Test
	void toEntityFromUpdateChangesOnlyTheRationaleAndKeepsTheStatus() {
		ControlMappingEntity existing = new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID, null,
				ReviewStatus.REJECTED, CREATED_AT, "admin-console", null, null, null);

		ControlMappingEntity entity = ControlMappingMapper.toEntity(existing,
				new ControlMappingUpdateRequestDto("Covers account reviews."));

		assertThat(entity).isEqualTo(new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID,
				"Covers account reviews.", ReviewStatus.REJECTED, CREATED_AT, "admin-console", null, null, null));
	}

	@Test
	void toResponseDtoCopiesEveryField() {
		ControlMappingEntity entity = new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID, "Covers it.",
				ReviewStatus.PENDING, CREATED_AT, "admin-console", null, null, null);

		ControlMappingResponseDto response = ControlMappingMapper.toResponseDto(entity);

		assertThat(response).isEqualTo(new ControlMappingResponseDto(ID, REQUIREMENT_ID, CONTROL_ID, "Covers it.",
				ReviewStatus.PENDING, CREATED_AT, "admin-console", null, null, null));
	}

	@Test
	void toEntityFromUpdateKeepsTheReviewFields() {
		Instant reviewedAt = Instant.parse("2026-12-10T09:00:00Z");
		ControlMappingEntity existing = new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID, null,
				ReviewStatus.APPROVED, CREATED_AT, "admin-console", "expert", reviewedAt, "Looks right.");

		ControlMappingEntity entity = ControlMappingMapper.toEntity(existing,
				new ControlMappingUpdateRequestDto("Covers account reviews."));

		assertThat(entity).isEqualTo(new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID,
				"Covers account reviews.", ReviewStatus.APPROVED, CREATED_AT, "admin-console", "expert", reviewedAt,
				"Looks right."));
	}

	@Test
	void toEntityFromReviewSetsTheStatusAndReviewFieldsAndKeepsTheRest() {
		Instant reviewedAt = Instant.parse("2026-12-10T09:00:00Z");
		ControlMappingEntity existing = new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID, "Covers it.",
				ReviewStatus.PENDING, CREATED_AT, "admin-console", null, null, null);

		ControlMappingEntity entity = ControlMappingMapper.toEntity(existing,
				new ControlMappingReviewRequestDto(ReviewStatus.APPROVED, "expert", "Looks right."), reviewedAt);

		assertThat(entity).isEqualTo(new ControlMappingEntity(ID, REQUIREMENT_ID, CONTROL_ID, "Covers it.",
				ReviewStatus.APPROVED, CREATED_AT, "admin-console", "expert", reviewedAt, "Looks right."));
	}

}
