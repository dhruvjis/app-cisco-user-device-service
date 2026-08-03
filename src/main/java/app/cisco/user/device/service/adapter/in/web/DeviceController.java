package app.cisco.user.device.service.adapter.in.web;

import app.cisco.user.device.service.application.port.in.DeviceUseCase;
import app.cisco.user.device.service.dto.AddDeciceRequest;
import app.cisco.user.device.service.dto.DeviceResponse;
import app.cisco.user.device.service.dto.PreferredDeviceRequest;
import app.cisco.user.device.service.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users/{userId}")
public class DeviceController {

    private final DeviceUseCase deviceService;

    public DeviceController(DeviceUseCase deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping("/devices")
    @ResponseStatus(HttpStatus.CREATED)
    public DeviceResponse addDevice(
            @PathVariable UUID userId,
            @Valid @RequestBody AddDeciceRequest request
    ) {
        return deviceService.addDevice(userId, request);
    }

    @GetMapping("/devices")
    public List<DeviceResponse> listDevices(@PathVariable UUID userId) {
        return deviceService.listDevicesForUser(userId);
    }

    @DeleteMapping("/devices/{deviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDevice(
            @PathVariable UUID userId,
            @PathVariable UUID deviceId
    ) {
        deviceService.deleteDevice(userId, deviceId);
    }

    @PutMapping("/preferred-device")
    public UserResponse updatePreferredDevice(
            @PathVariable UUID userId,
            @Valid @RequestBody PreferredDeviceRequest request
    ) {
        return deviceService.updatePreferredDevice(userId, request);
    }
}
