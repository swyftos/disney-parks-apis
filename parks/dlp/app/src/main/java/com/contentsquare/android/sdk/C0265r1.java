package com.contentsquare.android.sdk;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0265r1 implements J7 {

    @NotNull
    public final C0256q1 a;

    public C0265r1(@NotNull C0256q1 c0256q1) {
        Intrinsics.checkNotNullParameter(c0256q1, "etrScreenEventTracker");
        this.a = c0256q1;
    }

    @Override // com.contentsquare.android.sdk.J7
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("etrp", String.valueOf(this.a.a));
    }
}
