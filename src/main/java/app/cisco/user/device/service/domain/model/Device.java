package app.cisco.user.device.service.domain.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "app_cisco_user_devices")
public class Device {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String deviceName;

    @Column(nullable = false)
    private String deviceModel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    protected Device() {
        // Required by JPA
    }

    public Device(String deviceName, String deviceModel, User user) {
        this.id = UUID.randomUUID();
        this.deviceName = deviceName;
        this.deviceModel = deviceModel;
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public User getUser() {
        return user;
    }
}
