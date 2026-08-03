package app.cisco.user.device.service.adapter.out.persistence;

import app.cisco.user.device.service.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface JpaUserRepository extends JpaRepository<User, UUID> {
}
