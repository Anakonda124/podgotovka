package com.example.z1_var2regemployee;

import java.util.HashMap;
import java.util.Map;

public class ValidationResult {

    Map<String, String> errors = new HashMap<>();


    public boolean isValid(){
        return errors.isEmpty();
    }

    public void add(String error, String errorMessage){
        errors.put(error, errorMessage);
    }

    public Map<String, String> getErrors(){
        return errors;
    }
}
