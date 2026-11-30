package com.disney.wdpro.support.input.filter;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.UnderlineSpan;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MaxCharacterInputFilter implements InputFilter {
    private final String emptyStr;
    private final String regStr;
    private String specialRegStr;

    public MaxCharacterInputFilter(String str, String str2) {
        this.regStr = str;
        this.emptyStr = str2;
        if (str.contains("(?! )")) {
            this.specialRegStr = str.replace("(?! )", "");
        } else {
            this.specialRegStr = "";
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (spanned.toString().length() > 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            Object[] spans = spannableString.getSpans(0, spannableString.length(), Object.class);
            if (spans != null) {
                for (Object obj : spans) {
                    if (obj instanceof UnderlineSpan) {
                        String[] strArrSplit = spanned.toString().split(" ");
                        int length = strArrSplit.length;
                        if (length >= 1 && charSequence.equals(strArrSplit[length - 1])) {
                            charSequence = "";
                            break;
                        }
                        charSequence = " ";
                        break;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(this.specialRegStr) && spanned.toString().length() > 1 && spanned.toString().startsWith(" ") && !" ".equals(charSequence.toString())) {
            if (Pattern.matches(this.specialRegStr, spanned.toString() + ((Object) charSequence))) {
                return null;
            }
            return this.emptyStr;
        }
        if (i2 <= i) {
            return null;
        }
        if (Pattern.matches(this.regStr, spanned.toString() + ((Object) charSequence))) {
            return null;
        }
        return this.emptyStr;
    }
}
