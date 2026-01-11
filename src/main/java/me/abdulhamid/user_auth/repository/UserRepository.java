package me.abdulhamid.user_auth.repository;

import me.abdulhamid.user_auth.entity.UserEntity;
import me.abdulhamid.user_auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
