package app.cisco.user.device.service.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(@NotBlank(message = "User name is required")
                                 String name) {
}
