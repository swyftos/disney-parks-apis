package com.disney.wdpro.commercecheckout.util;

import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class InputFilterDictionarySuggestion implements InputFilter {
    private boolean isCharacterAllowed(char c) {
        return Character.isLetter((int) c) || Character.isSpaceChar(c) || '\'' == c || '-' == c;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (charSequence instanceof SpannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (int i5 = i2 - 1; i5 >= i; i5--) {
                if (!isCharacterAllowed(charSequence.charAt(i5))) {
                    spannableStringBuilder.delete(i5, i5 + 1);
                }
            }
            return charSequence;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i));
            if (isCharacterAllowed(charSequence.charAt(i))) {
                sb.append(chValueOf);
            }
            i++;
        }
        return sb.toString();
    }
}
