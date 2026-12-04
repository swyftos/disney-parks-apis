package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class J2 implements D1 {
    public long a;

    @Override // com.contentsquare.android.sdk.D1
    public final void a() {
        this.a = 0L;
    }

    @Override // com.contentsquare.android.sdk.D1
    public final void a(@NotNull AbstractC0181i6 abstractC0181i6) {
        Intrinsics.checkNotNullParameter(abstractC0181i6, "event");
        if (abstractC0181i6.getTimestamp() > this.a) {
            this.a = abstractC0181i6.getTimestamp();
        }
    }
}
