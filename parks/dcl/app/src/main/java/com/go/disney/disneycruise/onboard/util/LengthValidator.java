package com.go.disney.disneycruise.onboard.util;

import com.disney.wdpro.support.input.validation.AbstractValidator;

/* JADX INFO: loaded from: classes5.dex */
public class LengthValidator extends AbstractValidator {
    private int length;

    public LengthValidator(int length) {
        this.length = length;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        return input.length() == this.length;
    }
}
