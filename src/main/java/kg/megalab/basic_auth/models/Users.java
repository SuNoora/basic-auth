package kg.megalab.basic_auth.models;

import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Users {

    @Id
    @GeneratedValue
    Long id;
    @Column(unique = true, nullable = false)
    String login;
    @Column(nullable = false)
    String password;
}
