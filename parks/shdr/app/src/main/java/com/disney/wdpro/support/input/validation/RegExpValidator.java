package com.disney.wdpro.support.input.validation;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class RegExpValidator extends AbstractValidator {
    private Pattern pattern;

    public RegExpValidator(String str) {
        this.pattern = Pattern.compile(str);
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String str) {
        Pattern pattern = this.pattern;
        if (pattern != null) {
            return pattern.matcher(str).matches();
        }
        return true;
    }
}
