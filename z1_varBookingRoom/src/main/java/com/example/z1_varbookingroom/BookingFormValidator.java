package com.example.z1_varbookingroom;

import java.time.LocalDateTime;
import java.util.Set;

public class BookingFormValidator {
    //    Бронирование номера в отеле 
//1) Имя - до 40 символов
//2) Почта - до 64 символов, формат и после @ должно обязательно быть company.ru
//3) Дата начала брони - не ранее чем за 30 дней от текущей даты
//4) Дата конца брони - не ранее, чем через 4 часа после Начала брони 
//5) Номер комнаты - значение из списка

    Set<Integer> roomNumbers = Set.of(100, 101, 102, 103, 104, 105);

    public ValidationResult validate(BookingForm form) {
        ValidationResult result = new ValidationResult();
        
        //1) Имя - до 40 символов
        if (form.getFullName() == null || form.getFullName().isBlank()) {
            result.add("fullName", "Поле не должно быть пустым");
        } else if (form.getFullName().length() > 40) {
            result.add("fullName", "длина имени не должна превышать 40 символов");
        } else if (!form.getFullName().matches("^[а-яА-ЯёЁ\\s-]+$")) {
            result.add("fullName", "Имя не должно содержать спецсимволы");
        }

        //2) Почта - до 64 символов, формат и после @ должно обязательно быть company.ru
        if (form.getEmail() == null || form.getEmail().isBlank()) {
            result.add("email", "Поле не должно быть пустым");
        } else if (form.getEmail().length() > 64) {
            result.add("email", "длина почты не должна превышать 64 символа");
        } else if (!form.getEmail().matches("^[\\w.-]+@company\\.ru$")) {
            result.add("email", "Почта должна соответствовать формату name@company.ru");
        }
        //3) Дата начала брони - не ранее чем за 30 дней от текущей даты
        if (form.getStartDate() == null) {
            result.add("startDate", "Поле не должно быть пустым");
        } else if (form.getStartDate().isBefore(LocalDateTime.now().plusDays(30))) {
            result.add("startDate", "Дата начала брони - не ранее чем за 30 дней от текущей даты");
        }
        //4) Дата конца брони - не ранее, чем через 4 часа после Начала брони 
        if (form.getEndDate() == null) {
            result.add("endDate", "Поле не должно быть пустым");
        } else if (form.getEndDate().isBefore(form.getStartDate().plusHours(4))) {
            result.add("endDate", "Дата конца брони - не ранее, чем через 4 часа после Начала брони");
        }
        //5) Номер комнаты - значение из списка
        if (form.getRoomNumber() == null) {
            result.add("roomNumber", "Поле не должно быть пустым");
        } else if (!roomNumbers.contains(form.getRoomNumber())) {
            result.add("roomNumber", "Номер комнаты должен быть значением из списка");
        }

        return result;
    }

}
