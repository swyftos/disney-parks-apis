package com.disney.cruise.disneycruise.views;

import com.disney.wdpro.support.input.validation.AbstractValidator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
