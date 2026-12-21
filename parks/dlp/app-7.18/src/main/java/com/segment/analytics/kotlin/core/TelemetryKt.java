package com.segment.analytics.kotlin.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "err", "", "logError", "(Ljava/lang/Throwable;)V", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TelemetryKt {
    public static final void logError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "err");
        ErrorsKt.reportInternalError(Analytics.INSTANCE, th);
    }
}
