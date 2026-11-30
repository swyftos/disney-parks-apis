package com.disney.wdpro.dine.util;

import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TenDigitPhoneNumberFormattingTextWatcher implements TextWatcher {
    private AtomicBoolean mSelfChange = new AtomicBoolean();

    private void replaceText(Editable editable, String str) {
        editable.replace(0, editable.length(), str);
        this.mSelfChange.set(true);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.mSelfChange.get()) {
            this.mSelfChange.set(false);
            return;
        }
        String string = editable.toString();
        if (string.matches(Constants.REGEX_TEN_DIGIT_PHONE_NUMBER)) {
            replaceText(editable, DineUtils.formatPhoneNumber(string));
        } else if (string.matches(Constants.REGEX_VALID_PHONE_NUMBER)) {
            replaceText(editable, PhoneNumberUtils.stripSeparators(string));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
