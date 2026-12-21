package com.disney.wdpro.support.input.validation;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RegExpValidator extends AbstractValidator {
    private Pattern pattern;

    public RegExpValidator(String regExp) {
        this.pattern = Pattern.compile(regExp);
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        Pattern pattern = this.pattern;
        if (pattern != null) {
            return pattern.matcher(input).matches();
        }
        return true;
    }
}
