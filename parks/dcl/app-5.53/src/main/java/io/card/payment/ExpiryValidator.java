package io.card.payment;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class ExpiryValidator implements Validator {
    private boolean fullLength;
    public int month;
    public int year;

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public ExpiryValidator() {
    }

    public ExpiryValidator(int i, int i2) {
        this.month = i;
        this.year = i2;
        this.fullLength = i > 0 && i2 > 0;
        if (i2 < 2000) {
            this.year = i2 + 2000;
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Date dateForString;
        this.fullLength = editable.length() >= 5;
        String string = editable.toString();
        if (string == null || (dateForString = CreditCardNumber.getDateForString(string)) == null) {
            return;
        }
        this.month = dateForString.getMonth() + 1;
        int year = dateForString.getYear();
        this.year = year;
        if (year < 1900) {
            this.year = year + 1900;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.month = 0;
        this.year = 0;
        this.fullLength = false;
    }

    @Override // io.card.payment.Validator
    public String getValue() {
        return String.format("%02d/%02d", Integer.valueOf(this.month), Integer.valueOf(this.year % 100));
    }

    @Override // io.card.payment.Validator
    public boolean hasFullLength() {
        return this.fullLength;
    }

    @Override // io.card.payment.Validator
    public boolean isValid() {
        int i = this.month;
        if (i < 1 || 12 < i) {
            return false;
        }
        Date date = new Date();
        if (this.year > date.getYear() + 1915) {
            return false;
        }
        return this.year > date.getYear() + 1900 || (this.year == date.getYear() + 1900 && this.month >= date.getMonth() + 1);
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int i5;
        int i6 = i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (i3 == 0 && spannableStringBuilder.length() > 0 && '1' < spannableStringBuilder.charAt(0) && spannableStringBuilder.charAt(0) <= '9') {
            spannableStringBuilder.insert(0, (CharSequence) "0");
            i6++;
        }
        int i7 = i4 - i3;
        if (i3 - i7 <= 2 && (i3 + i6) - i7 >= 2 && ((i5 = 2 - i3) == i6 || (i5 >= 0 && i5 < i6 && spannableStringBuilder.charAt(i5) != '/'))) {
            spannableStringBuilder.insert(i5, (CharSequence) "/");
            i6++;
        }
        String string = new SpannableStringBuilder(spanned).replace(i3, i4, (CharSequence) spannableStringBuilder, i, i6).toString();
        if (string.length() >= 1 && (string.charAt(0) < '0' || '1' < string.charAt(0))) {
            return "";
        }
        if (string.length() >= 2) {
            if (string.charAt(0) != '0' && string.charAt(1) > '2') {
                return "";
            }
            if (string.charAt(0) == '0' && string.charAt(1) == '0') {
                return "";
            }
        }
        return string.length() > 5 ? "" : spannableStringBuilder;
    }
}
