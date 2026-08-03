package app.cisco.user.device.service.application.port.out;


import app.cisco.user.device.service.domain.model.DeviceEvent;

public interface DeviceEventPublisher {

    void publish(DeviceEvent event);
}
