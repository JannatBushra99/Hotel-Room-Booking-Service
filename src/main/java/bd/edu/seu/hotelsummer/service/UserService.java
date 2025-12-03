package bd.edu.seu.hotelsummer.service;

import bd.edu.seu.hotelsummer.model.User;
import bd.edu.seu.hotelsummer.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {
        return userRepository.save(user);
    }
    public List<User> getAll() {
        return userRepository.findAll();
    }
}
