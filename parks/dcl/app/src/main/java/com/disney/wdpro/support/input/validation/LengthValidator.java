package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
