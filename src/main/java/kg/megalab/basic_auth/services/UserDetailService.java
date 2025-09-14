package kg.megalab.basic_auth.services;

import kg.megalab.basic_auth.models.Users;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserDetailService extends UserDetailsService {

    void save(Users users);
}
