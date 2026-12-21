package com.disney.wdpro.profile_ui.ui.validation;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.input.filter.SpecialCharacterInputFilter;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostalCodeInputFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/PostalCodeInputFilter;", "Lcom/disney/wdpro/support/input/filter/SpecialCharacterInputFilter;", "()V", "isCharAllowed", "", "c", "", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PostalCodeInputFilter extends SpecialCharacterInputFilter {
    @Override // com.disney.wdpro.support.input.filter.SpecialCharacterInputFilter, com.disney.wdpro.support.input.filter.Filter
    protected boolean isCharAllowed(char c) {
        return super.isCharAllowed(c) || c == '-';
    }
}
