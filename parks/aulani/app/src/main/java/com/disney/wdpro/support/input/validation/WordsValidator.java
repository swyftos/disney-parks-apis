package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class WordsValidator extends AbstractValidator {
    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        for (char c : input.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ' && c != '-') {
                return false;
            }
        }
        return true;
    }
}
