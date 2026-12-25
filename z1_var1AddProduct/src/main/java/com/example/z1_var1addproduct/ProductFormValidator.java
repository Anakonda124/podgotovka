package com.example.z1_var1addproduct;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class ProductFormValidator {


//- Наименование товара — строка, обязательное поле, не более 100 символов, без специальных символов.
//- Артикул — ровно 10 цифр, должен быть уникальным в пределах базы.
//- Дата поступления — обязательная дата, не может быть позднее текущей даты.
//- Цена — число строго больше нуля, ровно два знака после запятой.
//- Количество — целое число от 1 до 10 000 включительно.

    Set<String> articles = new HashSet<>();

    public void addExistingArticle(String article) {
        articles.add(article);
    }

    public ValidationResult validate(ProductForm form) {
        ValidationResult result = new ValidationResult();

//        productName
        if (form.getProductName() == null || form.getProductName().isBlank()) {
            result.add("productName", "Поле не должно быть пустым");
        } else if (form.getProductName().length() > 100) {
            result.add("productName", "длина не должна превышать 100 символов");
        } else if (!form.getProductName().matches("^[а-яА-Я\\s-]+$")) {
            result.add("productName", "Наименование не должно содержать спецсимволы");
        }

//        article
        if (form.getArticle() == null || form.getArticle().isBlank()) {
            result.add("article", "Поле не должно быть пустым");
        } else if (!form.getArticle().matches("^\\d{10}$")) {
            result.add("article", "Артикул должен состоять только из 10 цифр");
        } else if (articles.contains(form.getArticle())) {
            result.add("article", "Артикул должен быть уникальным");
        }

        //- Дата поступления — обязательная дата, не может быть позднее текущей даты.
        if (form.getStartDate() == null) {
            result.add("startDate", "Поле не должно быть пустым");
        } else if (form.getStartDate().isAfter(LocalDate.now())) {
            result.add("startDate", "Дата поступления не может быть поздней текущей даты");
        }

        //- Цена — число строго больше нуля, ровно два знака после запятой.
        if (form.getPrice() == null) {
            result.add("price", "Поле не должно быть пустым");
        } else if (form.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            result.add("price", "Цена должна быть больше нуля");
        } else if (form.getPrice().scale() != 2) {
            result.add("price", "Должно быть ровно 2 знака после запятой");
        }

        //- Количество — целое число от 1 до 10 000 включительно.
        if (form.getCount() == null) {
            result.add("count", "Поле не должно быть пустым");
        } else if (form.getCount() < 1 || form.getCount() > 10000) {
            result.add("count", "Количество должно быть в диапозоне от 1 до 10000 включительно");
        }
        return result;
    }
}
