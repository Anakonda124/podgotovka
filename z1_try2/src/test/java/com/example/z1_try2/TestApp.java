package com.example.z1_try2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {

    BookingFormValidator validator;

    @BeforeEach
    void setUp(){
    validator = new BookingFormValidator();
    }

    //1) Имя - до 40 символов
//2) Почта - до 64 символов, формат и после @ должно обязательно быть company.ru
//3) Дата начала брони - не ранее чем за 30 дней от текущей даты
//4) Дата конца брони - не ранее, чем через 4 часа после Начала брони
//5) Номер комнаты - значение из списка

    public BookingForm createValidBooking(){
        BookingForm form = new BookingForm();
        form.setFullName("Иванов Иван Иванович");
        form.setEmail("test@company.ru");
        form.setStartDate(LocalDateTime.of(2027, 1, 26, 0, 0,0 ));
        form.setEndDate(LocalDateTime.of(2027, 1, 26, 5, 0,0));
        form.setRoomNumber("001");
        return form;
    }
    @Test
    void test1CreateValidBooking(){
        BookingForm form = createValidBooking();
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertTrue(result.isValid());
    }

    @Test
    void test2InvalidName(){
        BookingForm form = createValidBooking();
        form.setFullName("123");
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertFalse(result.isValid());
        assertNotNull(result.getErrors().get("fullName"));
    }

    @Test
    void test3InvalidStartDate(){
        BookingForm form = createValidBooking();
        form.setStartDate(LocalDateTime.now().plusDays(28));
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertFalse(result.isValid());
        assertNotNull(result.getErrors().get("startDate"));
    }
    @Test
    void test4InvalidEndDate(){
        BookingForm form = createValidBooking();
        form.setEndDate(LocalDateTime.now().plusHours(3));
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertFalse(result.isValid());
        assertNotNull(result.getErrors().get("endDate"));
    }
    @Test
    void test5ValidEndDate(){
        BookingForm form = createValidBooking();
        form.setEndDate(LocalDateTime.now().plusHours(4));
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertFalse(result.isValid());
        assertNotNull(result.getErrors().get("endDate"));
    }

    @Test
    void test6RoomNumberNotFromList(){
        BookingForm form = createValidBooking();
        form.setRoomNumber("100");
        ValidationResult result =validator.validate(form);
        System.out.println(result.getErrors());
        assertFalse(result.isValid());
        assertNotNull(result.getErrors().get("roomNumber"));
    }

}
