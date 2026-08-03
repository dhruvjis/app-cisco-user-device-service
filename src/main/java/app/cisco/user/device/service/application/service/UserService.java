package app.cisco.user.device.service.application.service;

import app.cisco.user.device.service.application.port.in.UserUseCase;
import app.cisco.user.device.service.application.port.out.UserRepository;
import app.cisco.user.device.service.domain.model.User;
import app.cisco.user.device.service.dto.CreateUserRequest;
import app.cisco.user.device.service.dto.UserResponse;
import app.cisco.user.device.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserService implements UserUseCase {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public UserResponse createUser(CreateUserRequest request) {
        User user = new User(request.name());
        User savedUser = userRepository.save(user);

        return UserResponse.from(savedUser);
    }

    @Transactional
    @Override
    public void deleteUser(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }

        userRepository.deleteById(userId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserResponse> listUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::from)
                .toList();
    }
}
