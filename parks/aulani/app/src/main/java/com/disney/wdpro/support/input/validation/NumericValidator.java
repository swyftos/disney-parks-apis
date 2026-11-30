package com.disney.wdpro.support.input.validation;

import android.text.TextUtils;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class NumericValidator extends AbstractValidator {
    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        return TextUtils.isDigitsOnly(input);
    }
}
