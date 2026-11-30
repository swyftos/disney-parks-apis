package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LengthValidator extends AbstractValidator {
    private int length;

    public LengthValidator(int i) {
        this.length = i;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String str) {
        return str.length() == this.length;
    }
}
