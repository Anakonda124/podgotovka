package com.example.z1_var2regemployee;

import java.time.LocalDate;

public class EmployeeForm {
//    - ФИО — обязательное поле, от 5 до 50 символов, только кириллица, пробелы и дефисы.
//- СНИЛС — ровно 11 цифр, с проверкой контрольного числа.
//- Электронная почта — обязательное поле, не более 60 символов, в формате user@domain.zone.
//- Дата приёма на работу — не ранее 01.01.2010 и не позднее текущей даты.
//- Должность — обязательное поле, одно из значений: Директор, Менеджер, Бухгалтер, Программист, Администратор.
    String fullName;
    String snils;
    String email;
    LocalDate inviteDate;
    String position;
    public LocalDate getInviteDate() {
        return inviteDate;
    }

    public void setInviteDate(LocalDate inviteDate) {
        this.inviteDate = inviteDate;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSnils() {
        return snils;
    }

    public void setSnils(String snils) {
        this.snils = snils;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }


}
