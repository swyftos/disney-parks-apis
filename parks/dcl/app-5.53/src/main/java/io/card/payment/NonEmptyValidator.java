package io.card.payment;

import android.text.Editable;
import android.text.Spanned;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class NonEmptyValidator implements Validator {
    private String value;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return null;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    NonEmptyValidator() {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.value = editable.toString().trim();
    }

    @Override // io.card.payment.Validator
    public String getValue() {
        return this.value;
    }

    @Override // io.card.payment.Validator
    public boolean hasFullLength() {
        return isValid();
    }

    @Override // io.card.payment.Validator
    public boolean isValid() {
        String str = this.value;
        return str != null && str.length() > 0;
    }
}
