package ru.projects.filmorate.model;

import org.springframework.stereotype.Component;
import ru.projects.filmorate.exceptions.ValidationException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class UserValidator {
    private static final int MAX_NAME_LENGTH = 50;
    private static final LocalDate MIN_BIRTHDAY = LocalDate.of(1900, 1,1);
    public void validateUser(User user) {
        validateBirthday(user.getBirthday());
        validateEmail(user.getEmail());
        validateLogin(user.getLogin());
        validateName(user.getName());
    }

    private void validateName(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new ValidationException("The name can't be more than "
                    + MAX_NAME_LENGTH, "name");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !(email.contains("@"))) {
            throw new ValidationException("the email cannot be empty and " +
                    "does not contain a character @", "email");
        }
    }

    private void validateBirthday(LocalDate birthday) {
        if (birthday.isBefore(MIN_BIRTHDAY) || birthday.isAfter(LocalDate.now())) {
            throw new ValidationException("There can be no DR in the future", birthday.format(DateTimeFormatter.BASIC_ISO_DATE));
        }
    }

    private void validateLogin(String login) {
        if (login == null || login.contains(" ")) {
            throw new ValidationException("The username cannot be empty or contain spaces.", "login");
        }
    }
}
