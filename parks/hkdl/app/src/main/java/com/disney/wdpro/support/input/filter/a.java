package com.disney.wdpro.support.input.filter;

import android.text.Spanned;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a extends c {
    @Override // com.disney.wdpro.support.input.filter.c, android.text.InputFilter
    public /* bridge */ /* synthetic */ CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return super.filter(charSequence, i, i2, spanned, i3, i4);
    }

    @Override // com.disney.wdpro.support.input.filter.c
    protected boolean isCharAllowed(char c) {
        return Character.isLetterOrDigit(c) || Character.isSpaceChar(c) || com.google.common.base.d.d("()-#&\"';.,:/").m(c);
    }
}
