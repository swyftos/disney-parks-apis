package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.support.input.validation.AbstractValidator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MinMaxLengthValidator extends AbstractValidator {
    private int maxLength;
    private int minLength;

    public MinMaxLengthValidator(int minLength, int maxLength) {
        this.minLength = minLength;
        this.maxLength = maxLength;
    }

    public boolean validate(String input) {
        return input.length() >= this.minLength && input.length() <= this.maxLength;
    }
}
