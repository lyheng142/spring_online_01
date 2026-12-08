package kh.edu.istad.restapi.utils;

import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.CustomerRepository;
import kh.edu.istad.restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserInitialize implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if(userRepository.count() == 0) {
            User userEntity = new User();
            userEntity.setId(UUID.randomUUID());
            userEntity.setFullName("Administrator");
            userEntity.setUsername("admin");
            userEntity.setPassword("lyheng142");
            userRepository.save(userEntity);

            User userEntity2 = new User();
            userEntity2.setId(UUID.randomUUID());
            userEntity2.setFullName("Editor");
            userEntity2.setUsername("sub-admin");
            userEntity2.setPassword("broke123");
            userRepository.save(userEntity2);
        }
    }

}
