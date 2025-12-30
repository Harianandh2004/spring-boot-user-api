package spring_boot_new.Hari.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot_new.Hari.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
