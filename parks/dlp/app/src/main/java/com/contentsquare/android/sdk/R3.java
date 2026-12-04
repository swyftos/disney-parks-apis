package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class R3 {

    @NotNull
    public final V6 a;

    @NotNull
    public final long[] b;
    public int c;
    public long d;
    public boolean e;

    public R3(@NotNull V6 v6) {
        Intrinsics.checkNotNullParameter(v6, "systemClock");
        this.a = v6;
        this.b = new long[10];
    }
}
