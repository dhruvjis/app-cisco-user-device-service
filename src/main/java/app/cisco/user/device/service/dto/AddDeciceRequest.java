package app.cisco.user.device.service.dto;

import jakarta.validation.constraints.NotBlank;

public record AddDeciceRequest(
        @NotBlank(message = "Device name is required")
        String deviceName,

        @NotBlank(message = "Device model is required")
        String deviceModel) {
}
