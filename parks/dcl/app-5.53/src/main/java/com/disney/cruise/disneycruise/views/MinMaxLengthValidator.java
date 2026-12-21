package com.disney.cruise.disneycruise.views;

import com.disney.wdpro.support.input.validation.AbstractValidator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
