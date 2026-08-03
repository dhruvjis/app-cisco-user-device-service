package app.cisco.user.device.service.adapter.out.persistence;

import app.cisco.user.device.service.application.port.out.UserRepository;
import app.cisco.user.device.service.domain.model.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class UserPersistenceAdapter implements UserRepository {
    private final JpaUserRepository repository;

    public UserPersistenceAdapter(JpaUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) { return repository.save(user); }

    @Override
    public boolean existsById(UUID userId) { return repository.existsById(userId); }

    @Override
    public void deleteById(UUID userId) { repository.deleteById(userId); }

    @Override
    public List<User> findAll() { return repository.findAll(); }

    @Override
    public Optional<User> findById(UUID userId) { return repository.findById(userId); }
}
