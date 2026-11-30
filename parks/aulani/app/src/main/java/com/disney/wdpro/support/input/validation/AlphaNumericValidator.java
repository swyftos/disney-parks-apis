package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AlphaNumericValidator extends AbstractValidator {
    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        for (char c : input.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
