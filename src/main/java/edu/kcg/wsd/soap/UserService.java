package edu.kcg.wsd.soap;


import edu.kcg.wsd.pojo.UserJPA;
import edu.kcg.wsd.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    //    private final Map<Integer, User> userStore =
//            new ConcurrentHashMap<>();
    //private final AtomicInteger idCounter = new AtomicInteger(1);
    @Autowired
    private UserRepository userRepository;

    public int registerUser(String name, String birthday,
                            String occupation) {
//        int userId = idCounter.getAndIncrement();
        UserJPA user = new UserJPA();
//        user.setUserId(userId);
        user.setName(name);
        user.setBirthday(birthday);
        user.setOccupation(occupation);
        UserJPA savedUser = userRepository.save(user);
        return savedUser.getUserId();
    }

    public UserJPA getUserInfo(int userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public List<UserJPA> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUserByID(int userId) {
        userRepository.deleteById(userId);
    }
}