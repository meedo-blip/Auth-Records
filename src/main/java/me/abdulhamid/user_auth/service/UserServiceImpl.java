package me.abdulhamid.user_auth.service;

import me.abdulhamid.user_auth.entity.UserEntity;
import me.abdulhamid.user_auth.model.User;
import me.abdulhamid.user_auth.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User save(User user) {
        UserEntity userEntity = new UserEntity(user.provider, user.providerAccountId, user.name, user.email, user.image);

        if(userRepository.findAll().stream()
                .anyMatch(u -> user.provider.equals(u.provider)
                && user.providerAccountId.equals(u.providerAccountId))
                || user.providerAccountId == null) {
            System.out.println("User cant be added: " + user.provider + ", " + user.providerAccountId);
            return null;
        }

        System.out.println("Saving user: " + user.provider + ", " + user.providerAccountId);
        userRepository.save(userEntity);
        return user;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll()
                .stream()
                .map(User::new)
                .toList();
    }

    @Override
    public User findById(long id) {
        return new User(userRepository.findById(id).orElse(null));
    }

    @Override
    public void deleteById(long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User update(User user) {
        UserEntity userEntity = new UserEntity(user.provider, user.providerAccountId, user.name, user.email, user.image);
        userEntity.id = user.id;
        userRepository.save(userEntity);
        return user;
    }
}
