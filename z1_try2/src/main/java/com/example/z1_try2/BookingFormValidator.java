package com.example.z1_try2;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.regex.Pattern;

public class BookingFormValidator {

    //Бронирование номера в отеле
//1) Имя - до 40 символов
//2) Почта - до 64 символов, формат и после @ должно обязательно быть company.ru
//3) Дата начала брони - не ранее чем за 30 дней от текущей даты
//4) Дата конца брони - не ранее, чем через 4 часа после Начала брони
//5) Номер комнаты - значение из списка
//    ^[а-яА-Яё-Ё\s]+$
//    ^[\w.-]+@[\w.-]+\.[\w]{2,}$
//    ^\d{3}$
    private Pattern NAME_PATTERN = Pattern.compile("^[а-яА-ЯёЁ\s]+$");
    private Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@company\\.ru$");
//    private Pattern ROOM_PATTERN = Pattern.compile("^\\d{3}$");


    Set<String> rooms = Set.of("001", "002", "003", "004", "005");

    public ValidationResult validate(BookingForm form) {
        ValidationResult result = new ValidationResult();
        
//       name
        if(form.getFullName() == null || form.getFullName().isBlank()) {
            result.add("fullName", "Имя не должно быть пустым");
        } else if (form.getFullName().length() > 40) {
            result.add("fullName", "Длина имени не может превышать 40 символов");
        } else if (!NAME_PATTERN.matcher(form.getFullName()).matches()) {
            result.add("fullName", "Недопустимый формат имени");
        }
//email
        if(form.getEmail() == null || form.getEmail().isBlank()) {
            result.add("email", "почта не должно быть пустым");
        } else if (form.getEmail().length() > 64) {
            result.add("email", "Длина почты не может превышать 64 символов");
        } else if (!EMAIL_PATTERN.matcher(form.getEmail()).matches()) {
            result.add("email", "Недопустимый формат почты");
        }
//3) Дата начала брони - не ранее чем за 30 дней от текущей даты
//        startDate
        if(form.getStartDate() == null) {
            result.add("startDate", "Дата не должно быть пустым");
        } else if (!form.getStartDate().isAfter(LocalDateTime.now().plusMonths(1))) {
            result.add("startDate", "Дата брони не может быть раньше чем за 30 дней от тек. даты");
        }
//4) Дата конца брони - не ранее, чем через 4 часа после Начала брони
//        endDate
        if(form.getEndDate() == null) {
            result.add("endDate", "Дата не должно быть пустым");
        } else if (!form.getEndDate().isAfter(form.getStartDate().plusHours(4))) {
            result.add("endDate", "Дата окончания брони не может быть раньше чем через 4 часа от начала брони");
        }
//        room number
        if(form.getRoomNumber() == null || form.getRoomNumber().isBlank()) {
            result.add("roomNumber", "номер комнаты не должно быть пустым");
        } else if (!rooms.contains(form.getRoomNumber())){
            result.add("roomNumber", "номер комнаты не из списка");
        }
        

        return result;
    }
}
