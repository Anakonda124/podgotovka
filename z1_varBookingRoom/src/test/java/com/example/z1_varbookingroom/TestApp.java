package com.example.z1_varbookingroom;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {
    BookingForm form;
    BookingFormValidator validator;

    @BeforeEach
    void setUp(){
        form = new BookingForm();
        validator = new BookingFormValidator();
        form.setFullName("Иванов Иван Иванович");
        form.setEmail("test@company.ru");
        form.setStartDate(LocalDateTime.of(2027,1,27, 0,0,0));
        form.setEndDate(LocalDateTime.of(2027,1,27, 23,0,0));
        form.setRoomNumber(101);
    }

    @Test
    void test01CreateValidBooking(){
        ValidationResult result = validator.validate(form);
        System.out.println(result.getErrors());
        assertTrue(result.isValid());
    }

    @Test
    void test02IncorrectFullNameFormat(){
        form.setFullName("!@#!");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("fullName"));
        assertEquals("Имя не должно содержать спецсимволы", result.getErrors().get("fullName"));
    }

    @Test
    void test03IncorrectEmailFormat(){
        form.setEmail("test@gmail.com"); // должно быть окончание @company.ru
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("email"));
        assertEquals("Почта должна соответствовать формату name@company.ru", result.getErrors().get("email"));
    }

    @Test
    void test04EmailLengthMoreThen64(){
        form.setEmail("a".repeat(60) + "@company.ru");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("email"));
        assertEquals("длина почты не должна превышать 64 символа", result.getErrors().get("email"));
    }
    //Бронирование номера в отеле
//1) Имя - до 40 символов
//2) Почта - до 64 символов, формат и после @ должно обязательно быть company.ru
//3) Дата начала брони - не ранее чем за 30 дней от текущей даты
//4) Дата конца брони - не ранее, чем через 4 часа после Начала брони
//5) Номер комнаты - значение из списка
    @Test
    void test05StartDateIsBeforeThan30DayIsNow(){
        form.setStartDate(LocalDateTime.of(2026,12,30,0,0,0));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("startDate"));
        assertEquals("Дата начала брони - не ранее чем за 30 дней от текущей даты", result.getErrors().get("startDate"));
    }

    @Test
    void test06EndDateIsBeforeThanStartDatePlus4Hours(){
        form.setStartDate(LocalDateTime.of(2027,1,27, 0,0,0));
        form.setEndDate(LocalDateTime.of(2027,1,27, 0,0,0).plusHours(3));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("endDate"));
        assertEquals("Дата конца брони - не ранее, чем через 4 часа после Начала брони", result.getErrors().get("endDate"));
    }
    //5) Номер комнаты - значение из списка
    @Test
    void test07RoomNumberIsNotFromList(){
        form.setRoomNumber(300);
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("roomNumber"));
        assertEquals("Номер комнаты должен быть значением из списка", result.getErrors().get("roomNumber"));
    }


}
