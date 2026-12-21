package com.disney.wdpro.support.input.filter;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class Filter implements InputFilter {
    protected abstract boolean isCharAllowed(char c);

    Filter() {
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        StringBuilder sb = new StringBuilder(end - start);
        boolean z = true;
        for (int i = start; i < end; i++) {
            char cCharAt = source.charAt(i);
            if (isCharAllowed(cCharAt)) {
                sb.append(cCharAt);
            } else {
                z = false;
            }
        }
        if (z) {
            return null;
        }
        if (!(source instanceof Spanned)) {
            return sb;
        }
        SpannableString spannableString = new SpannableString(sb);
        TextUtils.copySpansFrom((Spanned) source, start, sb.length(), null, spannableString, 0);
        return spannableString;
    }
}
