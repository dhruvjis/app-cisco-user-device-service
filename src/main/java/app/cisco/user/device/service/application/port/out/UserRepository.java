package app.cisco.user.device.service.application.port.out;

import app.cisco.user.device.service.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    User save(User user);

    boolean existsById(UUID userId);

    void deleteById(UUID userId);

    List<User> findAll();

    Optional<User> findById(UUID userId);
}
