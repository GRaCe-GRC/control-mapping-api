package io.github.gracegrc.controlmappingapi.domain.model.exception;

import io.github.gracegrc.controlmappingapi.domain.model.entity.ReviewStatus;
import java.util.UUID;

public class ControlMappingStatusUnchangedException extends RuntimeException {

	public ControlMappingStatusUnchangedException(UUID id, ReviewStatus status) {
		super("Control mapping " + id + " is already " + status + ".");
	}

}
