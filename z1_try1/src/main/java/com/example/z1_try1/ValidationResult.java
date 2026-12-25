package com.example.z1_try1;

import java.util.HashMap;
import java.util.Map;

public class ValidationResult {

    private Map<String, String> errors = new HashMap<>();

    public void add(String Error, String ErrorMessage){
        errors.put(Error, ErrorMessage);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
