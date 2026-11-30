package com.disney.wdpro.profile_ui.ui.validation;

import com.disney.wdpro.support.input.filter.e;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/PostalCodeInputFilter;", "Lcom/disney/wdpro/support/input/filter/e;", "<init>", "()V", "", "c", "", "isCharAllowed", "(C)Z", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PostalCodeInputFilter extends e {
    private static final char HYPHEN_CHARACTER = '-';

    @Override // com.disney.wdpro.support.input.filter.e, com.disney.wdpro.support.input.filter.c
    protected boolean isCharAllowed(char c) {
        return super.isCharAllowed(c) || c == '-';
    }
}
