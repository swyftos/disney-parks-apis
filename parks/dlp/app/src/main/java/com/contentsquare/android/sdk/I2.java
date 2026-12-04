package com.contentsquare.android.sdk;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class I2 implements J7 {

    @NotNull
    public final J2 a;

    public I2(@NotNull J2 j2) {
        Intrinsics.checkNotNullParameter(j2, "lastEventTimeTracker");
        this.a = j2;
    }

    @Override // com.contentsquare.android.sdk.J7
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("let", String.valueOf(this.a.a));
    }
}
