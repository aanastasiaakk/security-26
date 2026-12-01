/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.user;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserSeeder {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        if (userRepository.findByEmail("john@mail.com").isEmpty()) {
            User john = User.builder()
                    .firstName("John")
                    .lastName("Lennon")
                    .email("john@mail.com")
                    .password(passwordEncoder.encode("password"))
                    .role(Role.USER)
                    .build();

            userRepository.save(john);
        }
    }
}
