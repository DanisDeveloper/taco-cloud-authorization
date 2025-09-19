package galimullin.danis.taco_cloud_authorization;

import galimullin.danis.taco_cloud_authorization.model.User;
import galimullin.danis.taco_cloud_authorization.repository.UserRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;


@SpringBootApplication
public class TacoCloudAuthorizationApplication {

    public static void main(String[] args) {
        SpringApplication.run(TacoCloudAuthorizationApplication.class, args);
    }

    @Bean
    public ApplicationRunner dataLoader(UserRepository userRepository,
                                        PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.save(new User("danis", passwordEncoder.encode("password"), "ROLE_ADMIN"));
            userRepository.save(new User("galimullin", passwordEncoder.encode("password"), "ROLE_ADMIN"));
        };
    }
}
