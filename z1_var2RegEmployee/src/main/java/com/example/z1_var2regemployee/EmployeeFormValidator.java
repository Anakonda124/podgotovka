package com.example.z1_var2regemployee;

import java.time.LocalDate;
import java.util.Set;

public class EmployeeFormValidator {

    Set<String> positions = Set.of("Директор", "Менеджер", "Бухгалтер", "Программист", "Администратор");
    
    public ValidationResult validate(EmployeeForm form) {
        ValidationResult result = new ValidationResult();

        //- Должность — обязательное поле, одно из значений: Директор, Менеджер, Бухгалтер, Программист, Администратор.

        //    - ФИО — обязательное поле, от 5 до 50 символов, только кириллица, пробелы и дефисы.
        if (form.getFullName() == null || form.getFullName().isBlank()) {
            result.add("fullName", "Поле не должно быть пустым");
        } else if (!form.getFullName().matches("^[а-яА-ЯёЁ\\s-]{5,50}$")) {
            result.add("fullName", "Имя должно быть только из кириллицы, пробелов, дефисов и содержать от 5 до 50 символов");
        }
        //- СНИЛС — ровно 11 цифр, с проверкой контрольного числа.
        if (form.getSnils() == null || form.getSnils().isBlank()) {
            result.add("snils", "Поле не должно быть пустым");
        } else if (!form.getSnils().matches("^\\d{11}$")) {
            result.add("snils", "Снилс должен содержать ровно 11 цифр");
        }
        //- Электронная почта — обязательное поле, не более 60 символов, в формате user@domain.zone.
        if (form.getEmail() == null || form.getEmail().isBlank()) {
            result.add("email", "Поле не должно быть пустым");
        } else if (form.getEmail().length() > 60) {
            result.add("email", "Длина email не должна превышать 60 символов");
        } else if (!form.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[\\w]{2,}$")) {
            result.add("email", "email не соответствует формату user@domain.zone");
        }
        //- Дата приёма на работу — не ранее 01.01.2010 и не позднее текущей даты.
        if (form.getInviteDate() == null) {
            result.add("inviteDate", "Поле не должно быть пустым");
        } else if (form.getInviteDate().isBefore(LocalDate.of(2010, 01, 01)) || form.getInviteDate().isAfter(LocalDate.now())) {
            result.add("inviteDate", "Дата приема не дожна быть ранее 01.01.2010 и не позднее текущей даты");
        }
        
        //- Должность — обязательное поле, одно из значений: Директор, Менеджер, Бухгалтер, Программист, Администратор.
        if (form.getPosition() == null || form.getPosition().isBlank()) {
            result.add("position", "Поле не должно быть пустым");
        } else if (!positions.contains(form.getPosition())) {
            result.add("position", "Выбранная должность не входит в список значений");
        }
        return result;
    }
}
