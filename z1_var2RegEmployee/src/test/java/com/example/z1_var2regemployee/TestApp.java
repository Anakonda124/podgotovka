package com.example.z1_var2regemployee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {
    EmployeeForm form;
    EmployeeFormValidator validator;


    @BeforeEach
    void setUp() {
        validator = new EmployeeFormValidator();
        form = new EmployeeForm();
        form.setFullName("Иванов Иван Иванович");
        form.setSnils("12345678912");
        form.setEmail("test@gmail.com");
        form.setInviteDate(LocalDate.of(2025, 11, 1));
        form.setPosition("Программист");
    }

//    - ФИО — обязательное поле, от 5 до 50 символов, только кириллица, пробелы и дефисы.
//- СНИЛС — ровно 11 цифр, с проверкой контрольного числа.
//- Электронная почта — обязательное поле, не более 60 символов, в формате user@domain.zone.
//- Дата приёма на работу — не ранее 01.01.2010 и не позднее текущей даты.
//- Должность — обязательное поле, одно из значений: Директор, Менеджер, Бухгалтер, Программист, Администратор.

    @Test
    void test01CreateValidEmployee() {
        ValidationResult result = validator.validate(form);
        System.out.println(result.getErrors());
        assertTrue(result.isValid());
    }

    @Test
    void test02FullNameContainsSpecSymbols() {
        form.setFullName("@%");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("fullName"));
        assertEquals("Имя должно быть только из кириллицы, пробелов, дефисов и содержать от 5 до 50 символов", result.getErrors().get("fullName"));
    }

    @Test
    void test03SnilsMoreThenElevenDigits() {
        form.setSnils("1111111111111111111");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("snils"));
        assertEquals("Снилс должен содержать ровно 11 цифр", result.getErrors().get("snils"));
    }

    @Test
    void test04EmailMoreThenSixteenSymbols() {
        form.setEmail("a".repeat(56) + "@gmail.com");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("email"));
        assertEquals("Длина email не должна превышать 60 символов", result.getErrors().get("email"));
    }

    @Test
    void test05EmailIncorrectFormat() {
        form.setEmail("12312312@gmailCom");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("email"));
        assertEquals("email не соответствует формату user@domain.zone", result.getErrors().get("email"));
    }

    //- Дата приёма на работу — не ранее 01.01.2010 и не позднее текущей даты.
    @Test
    void test06InviteDateInFuture() {
        form.setInviteDate(LocalDate.now().plusDays(2));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("inviteDate"));
        assertEquals("Дата приема не дожна быть ранее 01.01.2010 и не позднее текущей даты", result.getErrors().get("inviteDate"));
    }

    //- Должность — обязательное поле, одно из значений: Директор, Менеджер, Бухгалтер, Программист, Администратор.
    @Test
    void test07PositionIsNotFromList() {
        form.setPosition("пупупу");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("position"));
        assertEquals("Выбранная должность не входит в список значений", result.getErrors().get("position"));
    }
}
