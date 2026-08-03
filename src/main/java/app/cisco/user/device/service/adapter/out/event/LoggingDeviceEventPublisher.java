package app.cisco.user.device.service.adapter.out.event;


import app.cisco.user.device.service.application.port.out.DeviceEventPublisher;
import app.cisco.user.device.service.domain.model.DeviceEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
public class LoggingDeviceEventPublisher implements DeviceEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(LoggingDeviceEventPublisher.class);

    @Override
    public void publish(DeviceEvent event) {
        log.info("Publishing device event: {}", event);
    }
}
