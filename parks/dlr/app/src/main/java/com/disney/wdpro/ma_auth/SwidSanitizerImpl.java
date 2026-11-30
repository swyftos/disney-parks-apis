package com.disney.wdpro.ma_auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma_auth/SwidSanitizerImpl;", "Lcom/disney/wdpro/ma_auth/SwidSanitizer;", "<init>", "()V", "getSwidWithCurlyBraces", "", "swid", "ma-auth_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SwidSanitizerImpl implements SwidSanitizer {
    @Override // com.disney.wdpro.ma_auth.SwidSanitizer
    @NotNull
    public String getSwidWithCurlyBraces(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return new Regex("^").replace(new Regex("^(\\{|%7B)+|(\\}|%7D)+$").replace(swid, ""), "{") + "}";
    }
}
