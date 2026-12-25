package com.example.z1_try1;

import java.time.LocalDate;
import java.time.Year;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class UserFormValidator {

//    "^[a-zA-Zа-яА-ЯёЁ\s-]+$"
//    "^[\w.-]+@[\w.-]\.[\w]{2,}$"
//    "^\+7-\d{3}-\d{3}-\d{2}-\d{2}$"
//    "^(?!00)\d{12}$"
//    "^$"

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Zа-яА-ЯёЁ\\s-]+$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[\\w]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+7-\\d{3}-\\d{3}-\\d{2}-\\d{2}$");
    private static final Pattern INN_PATTERN = Pattern.compile("^(?!00)\\d{12}$");
    private static final Pattern PASSPORT_PATTERN = Pattern.compile("^(?!00)\\d{4}\\s?\\d{6}$");


    private final Set<String> passports = new HashSet<>();

    public void addExistingPassport(String pass) {
        passports.add(pass);
    }


    public ValidationResult validate(UserForm form) {
        ValidationResult result = new ValidationResult();


//    имя
        if (form.getFullName().isBlank() || form.getFullName() == null) {
            result.add("fullName", "Имя не должно быть пустым");
        } else if (form.getFullName().length() > 40) {
            result.add("fullName", "Длина имени не должна превышать 40 символов");
        } else if (!NAME_PATTERN.matcher(form.getFullName()).matches()) {
            result.add("fullName", "Имя не должно содержать спецсимволы");
        }

        //    ДР
        if (form.getBirthDate() == null) {
            result.add("birthDate", "Дата рождения не должна быть пустой");
        } else if (!form.getBirthDate().isBefore(LocalDate.now().minusYears(16))) {
            result.add("birthDate", "Возраст должен быть больше 16");
        }
//email
        if (form.getEmail().isBlank() || form.getEmail() == null) {
            result.add("email", "Почта не должно быть пустым");
        } else if (form.getEmail().length() > 64) {
            result.add("email", "Длина Почты не должна превышать 64 символов");
        } else if (!EMAIL_PATTERN.matcher(form.getEmail()).matches()) {
            result.add("email", "Неверный формат почты");
        }
//phone
        if (form.getPhone().isBlank() || form.getPhone() == null) {
            result.add("phone", "Телефон не должно быть пустым");
        }else if (!PHONE_PATTERN.matcher(form.getPhone()).matches()) {
            result.add("phone", "Неверный формат телефона");
        }

        //Inn
        if (form.getInn().isBlank() || form.getInn() == null) {
            result.add("inn", "Инн не должно быть пустым");
        }  else if (!INN_PATTERN.matcher(form.getInn()).matches()) {
            result.add("inn", "Неверный формат Инн");
        }

        //pass
        if (form.getPassport().isBlank() || form.getPassport() == null) {
            result.add("passport", "паспорт не должно быть пустым");
        }  else if (!PASSPORT_PATTERN.matcher(form.getPassport()).matches()) {
            result.add("passport", "Неверный формат паспорта");
        } else if (passports.contains(form.getPassport())) {
            result.add("passport", "паспорт должен быть уникальным");
        }

        return result;
    }

}


