package com.example.z1_varregcar;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class CarFormValidator {

    //1. **Марка и модель** — обязательное поле, от 3 до 50 символов, допускаются только кириллические и латинские буквы, цифры, пробелы и дефисы.
//2. **Государственный номер** — ровно 9 символов в формате `А123ВС52` (кириллические буквы и цифры), должен быть уникальным в пределах базы данных.
//3. **Дата выпуска** — обязательная дата, не ранее 01.01.1990 и не позднее текущей даты.
//4. **Стоимость автомобиля** — число строго больше нуля, не более 20 000 000 рублей, ровно два знака после запятой.
//5. **Пробег** — целое число от 0 до 1 000 000 км включительно.

    Set<String> licensePlates = new HashSet<>();
    
    public void addExistingPlate(String plate){
        licensePlates.add(plate);
    }
    
    ValidationResult validate(CarForm form) {
        ValidationResult result = new ValidationResult();

        //1. **Марка и модель** — обязательное поле, от 3 до 50 символов, допускаются только кириллические и латинские буквы, цифры, пробелы и дефисы.
        if(form.getMark() == null || form.getMark().isBlank()){
            result.add("mark", "Поле не должно быть пустым");
        } else if (!form.getMark().matches("^[a-zA-Zа-яА-ЯёЁ0-9\\s-]{3,50}$")) {
            result.add("mark", "Поле марки не должно содержать спецсимволы");
        }
        
        //2. **Государственный номер** — ровно 9 символов в формате `А123ВС52` (кириллические буквы и цифры), должен быть уникальным в пределах базы данных.
        if(form.getLicensePlate() == null || form.getLicensePlate().isBlank()){
            result.add("licensePlate", "Поле не должно быть пустым");
        } else if (!form.getLicensePlate().matches("^[а-яА-ЯёЁ]{1}[0-9]{3}[а-яА-ЯёЁ]{2}[0-9]{2}$")) {
            result.add("licensePlate", "Поле Номер должно соответствовать формату `А123ВС52`");
        } else if (licensePlates.contains(form.getLicensePlate())) {
            result.add("licensePlate", "Номерной знак должен быть уникальным");
        }
        //3. **Дата выпуска** — обязательная дата, не ранее 01.01.1990 и не позднее текущей даты.
        if(form.getReleaseDate() == null){
            result.add("releaseDate", "Поле не должно быть пустым");
        } else if ((form.getReleaseDate().isBefore(LocalDate.of(1990,01,01))) || (form.getReleaseDate().isAfter(LocalDate.now()))) {
            result.add("releaseDate", "Дата не ранее 01.01.1990 и не позднее текущей даты");
        }

        //4. **Стоимость автомобиля** — число строго больше нуля, не более 20 000 000 рублей, ровно два знака после запятой.
        if(form.getPrice() == null){
            result.add("price", "Поле не должно быть пустым");
        } else if ((form.getPrice().compareTo(BigDecimal.ZERO) <= 0) || (form.getPrice().compareTo(new BigDecimal("20000000")) > 0)){
            result.add("price", "Цена должна быть строго больше нуля и не более 20 000 000 рублей");
        } else if (form.getPrice().scale() != 2) {
            result.add("price", "Цена должна содержать ровно 2 знака после запятой");
        }

        //5. **Пробег** — целое число от 0 до 1 000 000 км включительно.
        if(form.getMileage() == null){
            result.add("mileage", "Поле не должно быть пустым");
        } else if (form.getMileage() < 0 || form.getMileage() > 1000000) {
            result.add("mileage", "пробег должен быть от 0 до 1 000 000 км включительно");
        }


        return result;
    }
}
