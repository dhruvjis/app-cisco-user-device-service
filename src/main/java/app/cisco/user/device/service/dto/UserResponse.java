package app.cisco.user.device.service.dto;

import app.cisco.user.device.service.domain.model.User;

import java.util.UUID;

public record UserResponse(UUID id,
                           String name,
                           UUID preferredDeviceId) {

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getPreferredDeviceId()
        );
    }
}
