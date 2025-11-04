package com.example.liedetection.validation;

import com.example.liedetection.LieRule;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class KeywordListValidator implements ConstraintValidator<ValidKeywordList, LieRule.Keyword[]> {
    @Override
    public void initialize(ValidKeywordList constraintAnnotation) {
    }

    @Override
    public boolean isValid(LieRule.Keyword[] keywords, ConstraintValidatorContext context) {
        if (keywords == null || keywords.length == 0) {
            return false;
        }
        
        for (LieRule.Keyword keyword : keywords) {
            if (keyword == null || 
                keyword.getWord() == null || 
                keyword.getWord().trim().isEmpty() ||
                keyword.getWeight() < 0.0 || 
                keyword.getWeight() > 1.0) {
                return false;
            }
        }
        
        return true;
    }
}