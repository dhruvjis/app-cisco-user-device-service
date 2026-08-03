package app.cisco.user.device.service.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PreferredDeviceRequest(@NotNull(message = "Device id is required")
                                     UUID deviceId) {
}
