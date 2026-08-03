package app.cisco.user.device.service.dto;

import app.cisco.user.device.service.domain.model.Device;

import java.util.UUID;

public record DeviceResponse(UUID id,
                             String deviceName,
                             String deviceModel,
                             UUID userId) {

    public static DeviceResponse from(Device device) {
        return new DeviceResponse(
                device.getId(),
                device.getDeviceName(),
                device.getDeviceModel(),
                device.getUser().getId()
        );
    }
}
