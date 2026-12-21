package com.disney.wdpro.support.input.filter;

import android.text.Spanned;
import com.google.common.base.CharMatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
