package app.cisco.user.device.service.application.port.in;


import app.cisco.user.device.service.dto.CreateUserRequest;
import app.cisco.user.device.service.dto.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserUseCase {

    UserResponse createUser(CreateUserRequest request);

    void deleteUser(UUID userId);

    List<UserResponse> listUsers();
}
