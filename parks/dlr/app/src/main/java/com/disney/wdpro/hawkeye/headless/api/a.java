package com.disney.wdpro.hawkeye.headless.api;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", StringUtils.EMPTY, fp.a.MESSAGE_KEY, "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, fp.a.MESSAGE_KEY);
    }

    public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "The connection to the band timed out" : str);
    }
}
