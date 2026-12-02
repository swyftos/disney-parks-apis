package com.disney.wdpro.support.input.filter;

import android.text.Spanned;
import com.google.common.base.CharMatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AddressInputFilter extends Filter {
    @Override // com.disney.wdpro.support.input.filter.Filter, android.text.InputFilter
    public /* bridge */ /* synthetic */ CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        return super.filter(source, start, end, dest, dstart, dend);
    }

    @Override // com.disney.wdpro.support.input.filter.Filter
    protected boolean isCharAllowed(char c) {
        return Character.isLetterOrDigit(c) || Character.isSpaceChar(c) || CharMatcher.anyOf("()-#&\"';.,:/").matches(c);
    }
}
