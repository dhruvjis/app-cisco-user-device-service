package app.cisco.user.device.service.application.port.in;

import app.cisco.user.device.service.dto.AddDeciceRequest;
import app.cisco.user.device.service.dto.DeviceResponse;
import app.cisco.user.device.service.dto.PreferredDeviceRequest;
import app.cisco.user.device.service.dto.UserResponse;

import java.util.List;
import java.util.UUID;

public interface DeviceUseCase {

    DeviceResponse addDevice(UUID userId, AddDeciceRequest request);

    void deleteDevice(UUID userId, UUID deviceId);

    List<DeviceResponse> listDevicesForUser(UUID userId);

    UserResponse updatePreferredDevice(UUID userId, PreferredDeviceRequest request);
}
