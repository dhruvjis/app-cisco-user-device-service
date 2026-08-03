package app.cisco.user.device.service.domain.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "app_cisco_users")
public class User {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    private UUID preferredDeviceId;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Device> devices = new ArrayList<>();

    protected User() {
        // Required by JPA
    }

    public User(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public UUID getPreferredDeviceId() {
        return preferredDeviceId;
    }

    public void setPreferredDeviceId(UUID preferredDeviceId) {
        this.preferredDeviceId = preferredDeviceId;
    }

    public List<Device> getDevices() {
        return devices;
    }
}
