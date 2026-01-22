package sayan.dal;

import sayan.model.User;

import java.util.List;

public class DummyUserDBService {

    public List<User> getUsers() {
        return List.of(

                new User("ambik@gmail.com", "admin", "9xxxxxxx", 1000000, "SBI1234"),
                new User("sayan@gmail.com", "admin", "9xxxxxxx", 1000000, "AXISI1234"),
                new User("abhraneel@gmail.com", "12324", "9xxxxxxx", 1000000, "BOII1234"),
                new User("ambika@gmail.com", "12324", "9xxxxxxx", 1000000, "SBI123444"),
                new User("gayen@gmail.com", "12324", "9xxxxxxx", 1000000, "KMI1234")


        );
    }

    public User login(String email, String password) {
        for (User u : getUsers()) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;

            }


        }
        return null;
    }
}