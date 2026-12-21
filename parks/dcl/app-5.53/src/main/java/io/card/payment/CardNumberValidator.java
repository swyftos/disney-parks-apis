package io.card.payment;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class CardNumberValidator implements Validator {
    static final int[] AMEX_SPACER = {4, 11};
    static final int[] NORMAL_SPACER = {4, 9, 14};
    private String numberString;
    private int spacerToDelete;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public CardNumberValidator() {
    }

    public CardNumberValidator(String str) {
        this.numberString = str;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String digitsOnlyString = StringHelper.getDigitsOnlyString(editable.toString());
        this.numberString = digitsOnlyString;
        CardType cardTypeFromCardNumber = CardType.fromCardNumber(digitsOnlyString);
        int i = this.spacerToDelete;
        int i2 = 0;
        if (i > 1) {
            int i3 = i - 1;
            this.spacerToDelete = 0;
            if (i > i3) {
                editable.delete(i3, i);
            }
        }
        while (i2 < editable.length()) {
            char cCharAt = editable.charAt(i2);
            if ((cardTypeFromCardNumber.numberLength() == 15 && (i2 == 4 || i2 == 11)) || ((cardTypeFromCardNumber.numberLength() == 16 || cardTypeFromCardNumber.numberLength() == 14) && (i2 == 4 || i2 == 9 || i2 == 14))) {
                if (cCharAt != ' ') {
                    editable.insert(i2, " ");
                }
            } else if (cCharAt == ' ') {
                editable.delete(i2, i2 + 1);
                i2--;
            }
            i2++;
        }
    }

    @Override // io.card.payment.Validator
    public boolean hasFullLength() {
        if (TextUtils.isEmpty(this.numberString)) {
            return false;
        }
        return this.numberString.length() == CardType.fromCardNumber(this.numberString).numberLength();
    }

    @Override // io.card.payment.Validator
    public boolean isValid() {
        return hasFullLength() && CreditCardNumber.passesLuhnChecksum(this.numberString);
    }

    @Override // io.card.payment.Validator
    public String getValue() {
        return this.numberString;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int[] iArr;
        int i5;
        int i6 = i2;
        String digitsOnlyString = StringHelper.getDigitsOnlyString(new SpannableStringBuilder(spanned).replace(i3, i4, charSequence, i, i6).toString());
        int iNumberLength = CardType.fromCardNumber(digitsOnlyString).numberLength();
        if (digitsOnlyString.length() > iNumberLength) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (iNumberLength == 15) {
            iArr = AMEX_SPACER;
        } else {
            iArr = NORMAL_SPACER;
        }
        int i7 = i4 - i3;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            if (charSequence.length() == 0 && i3 == iArr[i8] && spanned.charAt(i3) == ' ') {
                this.spacerToDelete = iArr[i8];
            }
            int i9 = i3 - i7;
            int i10 = iArr[i8];
            if (i9 <= i10 && (i3 + i6) - i7 >= i10 && ((i5 = i10 - i3) == i6 || (i5 >= 0 && i5 < i6 && spannableStringBuilder.charAt(i5) != ' '))) {
                spannableStringBuilder.insert(i5, (CharSequence) " ");
                i6++;
            }
        }
        return spannableStringBuilder;
    }
}
