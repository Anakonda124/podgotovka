package com.example.z1_varregcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {
    private CarForm form;
    private CarFormValidator validator;
    @BeforeEach
    void setUp(){
        form = new CarForm();
        validator = new CarFormValidator();
        form.setMark("lada kalina");
        form.setLicensePlate("А123ВС52");
        form.setReleaseDate(LocalDate.of(2010,01,01));
        form.setPrice(new BigDecimal("500000.00"));
        form.setMileage(150000);
    }

    @Test
    void test01CreateValidCar(){
        ValidationResult result = validator.validate(form);
        System.out.println(result.getErrors());
        assertTrue(result.isValid());
    }

    @Test
    void test02SpecSymbolInMarkName(){
        form.setMark("@!@!");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("mark"));
        assertEquals("Поле марки не должно содержать спецсимволы", result.getErrors().get("mark"));
    }

    @Test
    void test03LicensePlateInvalidFormat(){
        form.setLicensePlate("1234561111");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("licensePlate"));
        assertEquals("Поле Номер должно соответствовать формату `А123ВС52`", result.getErrors().get("licensePlate"));
    }

    @Test
    void test04NotUniqueLicensePlate(){
        validator.addExistingPlate("А123ВС52");
        form.setLicensePlate("А123ВС52");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("licensePlate"));
        assertEquals("Номерной знак должен быть уникальным", result.getErrors().get("licensePlate"));
    }
    //1. **Марка и модель** — обязательное поле, от 3 до 50 символов, допускаются только кириллические и латинские буквы, цифры, пробелы и дефисы.
//2. **Государственный номер** — ровно 9 символов в формате `А123ВС52` (кириллические буквы и цифры), должен быть уникальным в пределах базы данных.
//3. **Дата выпуска** — обязательная дата, не ранее 01.01.1990 и не позднее текущей даты.
//4. **Стоимость автомобиля** — число строго больше нуля, не более 20 000 000 рублей, ровно два знака после запятой.
//5. **Пробег** — целое число от 0 до 1 000 000 км включительно.
    @Test
    void test05ReleaseDateIsBeforeThanMinLimit(){
        form.setReleaseDate(LocalDate.of(1989,01,01));
        ValidationResult result = validator.validate(form);
        System.out.println(result.getErrors());
        assertNotNull(result.getErrors().get("releaseDate"));
        assertEquals("Дата не ранее 01.01.1990 и не позднее текущей даты", result.getErrors().get("releaseDate"));
    }
    @Test
    void test06ReleaseDateIsAfterCurrentDate(){
        form.setReleaseDate(LocalDate.now().plusMonths(1));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("releaseDate"));
        assertEquals("Дата не ранее 01.01.1990 и не позднее текущей даты", result.getErrors().get("releaseDate"));
    }
    @Test
    void test07PriceOutOfMaxRange(){
        form.setPrice(new BigDecimal("9999999999999999.00"));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("price"));
        assertEquals("Цена должна быть строго больше нуля и не более 20 000 000 рублей", result.getErrors().get("price"));
    }

    @Test
    void test08MileageOutOfMinRange(){
        form.setMileage(-1);
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("mileage"));
        assertEquals("пробег должен быть от 0 до 1 000 000 км включительно", result.getErrors().get("mileage"));
    }



}
