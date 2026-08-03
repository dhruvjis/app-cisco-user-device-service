package app.cisco.user.device.service.application.service;

import app.cisco.user.device.service.application.port.in.DeviceUseCase;
import app.cisco.user.device.service.application.port.out.DeviceEventPublisher;
import app.cisco.user.device.service.application.port.out.DeviceRepository;
import app.cisco.user.device.service.application.port.out.UserRepository;
import app.cisco.user.device.service.domain.model.Device;
import app.cisco.user.device.service.domain.model.DeviceEvent;
import app.cisco.user.device.service.domain.model.DeviceEventType;
import app.cisco.user.device.service.domain.model.User;
import app.cisco.user.device.service.dto.AddDeciceRequest;
import app.cisco.user.device.service.dto.DeviceResponse;
import app.cisco.user.device.service.dto.PreferredDeviceRequest;
import app.cisco.user.device.service.dto.UserResponse;
import app.cisco.user.device.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class DeviceService implements DeviceUseCase {

    private final UserRepository userRepository;
    private final DeviceRepository deviceRepository;
    private final DeviceEventPublisher eventPublisher;

    public DeviceService(
            UserRepository userRepository,
            DeviceRepository deviceRepository,
            DeviceEventPublisher eventPublisher
    ) {
        this.userRepository = userRepository;
        this.deviceRepository = deviceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    @Override
    public DeviceResponse addDevice(UUID userId, AddDeciceRequest request) {
        User user = findUser(userId);

        Device device = new Device(
                request.deviceName(),
                request.deviceModel(),
                user
        );

        Device savedDevice = deviceRepository.save(device);

        eventPublisher.publish(DeviceEvent.of(DeviceEventType.DEVICE_ADDED, savedDevice));

        return DeviceResponse.from(savedDevice);
    }

    @Transactional
    @Override
    public void deleteDevice(UUID userId, UUID deviceId) {
        Device device = deviceRepository.findByIdAndUserId(deviceId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Device not found for user. userId=" + userId + ", deviceId=" + deviceId
                ));

        deviceRepository.delete(device);

        eventPublisher.publish(DeviceEvent.of(DeviceEventType.DEVICE_REMOVED, device));
    }

    @Transactional(readOnly = true)
    @Override
    public List<DeviceResponse> listDevicesForUser(UUID userId) {
        findUser(userId);

        return deviceRepository.findByUserId(userId)
                .stream()
                .map(DeviceResponse::from)
                .toList();
    }

    @Transactional
    @Override
    public UserResponse updatePreferredDevice(UUID userId, PreferredDeviceRequest request) {
        User user = findUser(userId);

        Device device = deviceRepository.findByIdAndUserId(request.deviceId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Device not found for user. userId=" + userId + ", deviceId=" + request.deviceId()
                ));

        user.setPreferredDeviceId(device.getId());

        eventPublisher.publish(DeviceEvent.of(DeviceEventType.DEVICE_UPDATED, device));

        return UserResponse.from(user);
    }

    private User findUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }
}
