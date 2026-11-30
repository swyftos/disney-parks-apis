package com.disney.wdpro.hawkeye.headless.agt.ota.asset;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", StringUtils.EMPTY, fp.a.MESSAGE_KEY, "<init>", "(Ljava/lang/String;)V", StringUtils.EMPTY, "throwable", "(Ljava/lang/Throwable;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends Exception {
    public a(@Nullable String str) {
        super(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Throwable th) {
        this(th.getMessage());
        Intrinsics.checkNotNullParameter(th, "throwable");
    }
}
