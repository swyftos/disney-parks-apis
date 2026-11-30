package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.support.input.validation.AbstractValidator;

/* JADX INFO: loaded from: classes5.dex */
public class MinMaxLengthValidator extends AbstractValidator {
    private int maxLength;
    private int minLength;

    public MinMaxLengthValidator(int minLength, int maxLength) {
        this.minLength = minLength;
        this.maxLength = maxLength;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        return input.length() >= this.minLength && input.length() <= this.maxLength;
    }
}
