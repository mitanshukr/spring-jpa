package org.example.entities;

import java.io.Serializable;
import java.util.Objects;

/*
 --- Rules for Composite Key Reference class ---:
1. Must be a public class
2. Must implement Serializable interface.
3. Must have no-arg constructor
4. Must override the equals() and hashCode() methods.

Note: These rules looks familiar to JavaBeans class with stricter definition.
 */

/*
--- From ChatGPT ----
Mandatory Conditions for @IdClass:
1. It must be Serializable
    1.a. This is crucial because JPA uses it in cache and distributed environments.
2. It must have a public no-arg constructor
3. It must override equals() and hashCode()
    3.a. JPA uses these methods to identify entities uniquely.
    3.b. These must be based on all fields in the composite key.
4. It should have the same field names and types as those annotated with @Id in the entity.
    4.a. Field names must exactly match the fields in the entity (case-sensitive).
    4.b. You don't need getters/setters, but it's common and good practice.
*/

public class UserDetailsCK implements Serializable {
    private String firstName;
    private String address;

    public UserDetailsCK() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserDetailsCK that = (UserDetailsCK) o;
        return Objects.equals(firstName, that.firstName) && Objects.equals(address, that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, address);
    }
}
