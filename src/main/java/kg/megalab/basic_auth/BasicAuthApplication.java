package kg.megalab.basic_auth;

import kg.megalab.basic_auth.models.Users;
import kg.megalab.basic_auth.services.UserDetailService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BasicAuthApplication implements CommandLineRunner {

	private final UserDetailService userDetailService;
	private final PasswordEncoder passwordEncoder;

    public BasicAuthApplication(UserDetailService userDetailService, PasswordEncoder passwordEncoder) {
        this.userDetailService = userDetailService;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
		SpringApplication.run(BasicAuthApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Users users = new Users();
		users.setLogin("admin");
		users.setPassword(passwordEncoder.encode("12345"));
		userDetailService.save(users);
	}
}
