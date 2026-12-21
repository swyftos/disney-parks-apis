package com.disney.wdpro.support.input.filter;

import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AlphanumericInputFilter implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        if (source instanceof SpannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) source;
            for (int i = end - 1; i >= start; i--) {
                if (!Character.isLetterOrDigit(source.charAt(i))) {
                    spannableStringBuilder.delete(i, i + 1);
                }
            }
            return source;
        }
        StringBuilder sb = new StringBuilder();
        while (start < end) {
            char cCharAt = source.charAt(start);
            if (Character.isLetterOrDigit(source.charAt(start))) {
                sb.append(cCharAt);
            }
            start++;
        }
        return sb.toString();
    }
}
