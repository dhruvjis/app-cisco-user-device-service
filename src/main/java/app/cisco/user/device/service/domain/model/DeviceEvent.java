package app.cisco.user.device.service.domain.model;

import java.time.Instant;
import java.util.UUID;

public record DeviceEvent(UUID eventId,
                          DeviceEventType eventType,
                          UUID userId,
                          UUID deviceId,
                          String deviceName,
                          String deviceModel,
                          Instant occurredAt) {

    public static DeviceEvent of(DeviceEventType eventType, Device device) {
        return new DeviceEvent(
                UUID.randomUUID(),
                eventType,
                device.getUser().getId(),
                device.getId(),
                device.getDeviceName(),
                device.getDeviceModel(),
                Instant.now()
        );
    }
}
