package com.disney.wdpro.self_encode_core.encode;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/k;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/disney/wdpro/self_encode_core/encode/i;", "logData", "<init>", "(Lcom/disney/wdpro/self_encode_core/encode/i;)V", "Lcom/disney/wdpro/self_encode_core/encode/i;", "a", "()Lcom/disney/wdpro/self_encode_core/encode/i;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends Exception {

    @NotNull
    private final LogData logData;

    public k(@NotNull LogData logData) {
        Intrinsics.checkNotNullParameter(logData, "logData");
        this.logData = logData;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final LogData getLogData() {
        return this.logData;
    }
}
