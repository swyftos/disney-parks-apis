package com.contentsquare.android.sdk;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0258q3 {

    @NotNull
    public final V6 a;
    public final long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    public C0258q3(@NotNull V6 v6) {
        Intrinsics.checkNotNullParameter(v6, "systemClockInstantiable");
        this.a = v6;
        this.b = SystemClock.elapsedRealtime();
    }
}
