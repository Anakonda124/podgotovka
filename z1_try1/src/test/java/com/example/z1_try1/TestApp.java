package com.example.z1_try1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {
    private UserFormValidator validator;
    UserForm form;

    @BeforeEach
    void setUp() {
        validator = new UserFormValidator();
        form = new UserForm();
        form.setFullName("Иванов Иван Иванович");
        form.setBirthDate(LocalDate.of(2000, 12, 26));
        form.setEmail("test@gmail.com");
        form.setPhone("+7-952-768-16-43");
        form.setInn("123456789123");
        form.setPassport("1234123456");
    }

//    private UserForm createValidUser() {
//        form = new UserForm();
//        form.setFullName("Иванов Иван Иванович");
//        form.setBirthDate(LocalDate.of(2026, 12, 26));
//        form.setEmail("test@gmail.com");
//        form.setPhone("+7-952-768-16-43");
//        form.setInn("123456789123");
//        form.setPassport("1234123456");
//        return form;
//    }

    @Test
    void test1Validuser() {
//        UserForm form = createValidUser();
        ValidationResult result = validator.validate(form);
        assertTrue(result.isValid());
    }

    @Test
    void test2InvalidName() {
//        UserForm form = createValidUser();
        form.setFullName("123");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("fullName"));
    }

    @Test
    void test3InvalidPhone() {
//        UserForm form = createValidUser();
        form.setPhone("+8-999-333-22-22");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("phone"));
    }

    @Test
    void test4InvalidInn() {
//        UserForm form = createValidUser();
        form.setInn("001212312312");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("inn"));
    }

    @Test
    void test5DuplicatePassport() {
//        UserForm form = createValidUser();
        validator.addExistingPassport("1234123456");
        ValidationResult result = validator.validate(form);
        assertEquals("паспорт должен быть уникальным", result.getErrors().get("passport"));
    }

    @Test
    void test6ValidNameLength() {
//        UserForm form = createValidUser();
        form.setFullName("A".repeat(40));
        ValidationResult result = validator.validate(form);
        System.out.println("1" + result.getErrors());
        assertNotEquals("Длина имени не должна превышать 40 символов", result.getErrors().get("fullName"));
    }


    @Test
    void test8ValidBirthdate() {
//        UserForm form = createValidUser();
        form.setBirthDate(LocalDate.now().minusYears(16).minusDays(1));
        ValidationResult result = validator.validate(form);
        System.out.println("3" + result.getErrors());
        assertNotEquals("Возраст должен быть больше 16", result.getErrors().get("birthDate"));
    }
}
