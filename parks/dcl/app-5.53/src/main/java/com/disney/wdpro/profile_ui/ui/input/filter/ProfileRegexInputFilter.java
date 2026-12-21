package com.disney.wdpro.profile_ui.ui.input.filter;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.input.filter.AddressInputFilter;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileRegexInputFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/input/filter/ProfileRegexInputFilter;", "Lcom/disney/wdpro/support/input/filter/AddressInputFilter;", "regExp", "", "(Ljava/lang/String;)V", "pattern", "Ljava/util/regex/Pattern;", "isCharAllowed", "", "c", "", "validateInputRegexChar", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileRegexInputFilter extends AddressInputFilter {
    private final Pattern pattern;

    public ProfileRegexInputFilter(String str) {
        Intrinsics.checkNotNullParameter(str, "regExp");
        Pattern patternCompile = Pattern.compile(str);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(regExp)");
        this.pattern = patternCompile;
    }

    @Override // com.disney.wdpro.support.input.filter.AddressInputFilter, com.disney.wdpro.support.input.filter.Filter
    protected boolean isCharAllowed(char c) {
        return validateInputRegexChar(c);
    }

    private final boolean validateInputRegexChar(char c) {
        return this.pattern.matcher(String.valueOf(c)).matches();
    }
}
