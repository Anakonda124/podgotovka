package com.example.z1_var1addproduct;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TestApp {
    //- Наименование товара — строка, обязательное поле, не более 100 символов, без специальных символов.
//- Артикул — ровно 10 цифр, должен быть уникальным в пределах базы.
//- Дата поступления — обязательная дата, не может быть позднее текущей даты.
//- Цена — число строго больше нуля, ровно два знака после запятой.
//- Количество — целое число от 1 до 10 000 включительно.
    ProductForm form;
    ProductFormValidator validator;

    @BeforeEach
    void setUp(){
    validator = new ProductFormValidator();
    form = new ProductForm();
    form.setProductName("Капуста");
    form.setArticle("1234567890");
    form.setStartDate(LocalDate.of(2026, 12, 24));
    form.setPrice(new BigDecimal("100.20"));
    form.setCount(5);
    }

    @Test
    void test01CreateValidProduct(){
        ValidationResult result = validator.validate(form);
        System.out.println(result.getErrors());
        assertTrue(result.isValid());
    }

    @Test
    void test02NotUniqueArticle(){
        validator.addExistingArticle("1231231231");
        form.setArticle("1231231231");
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("article"));
        assertEquals("Артикул должен быть уникальным", result.getErrors().get("article"));
    }

    //- Дата поступления — обязательная дата, не может быть позднее текущей даты.
    @Test
    void test03InvalidStartDate(){
        form.setStartDate(LocalDate.now().plusDays(2));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("startDate"));
        assertEquals("Дата поступления не может быть поздней текущей даты", result.getErrors().get("startDate"));
    }
    //- Цена — число строго больше нуля, ровно два знака после запятой.
    @Test
    void test04InvalidPriceScale(){
        form.setPrice(new BigDecimal("100.2"));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("price"));
        assertEquals("Должно быть ровно 2 знака после запятой", result.getErrors().get("price"));
    }

    @Test
    void test05PriceEqualZero(){
        form.setPrice(new BigDecimal("0"));
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("price"));
        assertEquals("Цена должна быть больше нуля", result.getErrors().get("price"));
    }

    //- Количество — целое число от 1 до 10 000 включительно.
    @Test
    void test06InvalidCount(){
        form.setCount(100000);
        ValidationResult result = validator.validate(form);
        assertNotNull(result.getErrors().get("count"));
        assertEquals("Количество должно быть в диапозоне от 1 до 10000 включительно", result.getErrors().get("count"));
    }

}
