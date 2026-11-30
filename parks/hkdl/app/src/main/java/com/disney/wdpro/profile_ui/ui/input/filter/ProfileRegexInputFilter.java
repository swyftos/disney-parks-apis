package com.disney.wdpro.profile_ui.ui.input.filter;

import com.disney.wdpro.support.input.filter.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/input/filter/ProfileRegexInputFilter;", "Lcom/disney/wdpro/support/input/filter/a;", "", "regExp", "<init>", "(Ljava/lang/String;)V", "", "c", "", "validateInputRegexChar", "(C)Z", "isCharAllowed", "Ljava/util/regex/Pattern;", "pattern", "Ljava/util/regex/Pattern;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileRegexInputFilter extends a {
    private final Pattern pattern;

    public ProfileRegexInputFilter(String str) {
        Intrinsics.checkNotNullParameter(str, "regExp");
        Pattern patternCompile = Pattern.compile(str);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this.pattern = patternCompile;
    }

    private final boolean validateInputRegexChar(char c) {
        return this.pattern.matcher(String.valueOf(c)).matches();
    }

    @Override // com.disney.wdpro.support.input.filter.a, com.disney.wdpro.support.input.filter.c
    protected boolean isCharAllowed(char c) {
        return validateInputRegexChar(c);
    }
}
