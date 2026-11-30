package com.disney.wdpro.support.input.validation;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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
