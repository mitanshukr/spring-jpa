package org.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "userDetails_with_ck",
        schema = "Onboarding"
)
// To define composite primary key (use @IdClass) // current implementation
// other way is to use @Embeddable and @EmbeddedId annotations
@IdClass(UserDetailsCK.class)
public class UserDetails_with_ck {
    @Id
    String firstName;
    String lastName;
    String email;
    String phone;
    @Id
    String address = "test address";

    public UserDetails_with_ck(String firstName, String lastName, String email, String phone) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }
}
