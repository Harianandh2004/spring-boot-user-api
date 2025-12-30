package spring_boot_new.Hari.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import spring_boot_new.Hari.entity.UserEntity;
import spring_boot_new.Hari.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserEntity> getUserById(Long id) {
        return userRepository.findById(id);
    }
}
	