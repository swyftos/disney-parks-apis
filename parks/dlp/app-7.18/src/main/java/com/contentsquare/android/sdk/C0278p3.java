package com.contentsquare.android.sdk;

import com.contentsquare.android.error.analysis.apierror.v2.EventProcessorPerformanceManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0278p3 {
    public final long a;
    public final long b;
    public final boolean c;

    @NotNull
    public final String d;

    public C0278p3(@NotNull String str, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(str, EventProcessorPerformanceManager.LOG_EVENT_ENDPOINT);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = str;
    }
}
