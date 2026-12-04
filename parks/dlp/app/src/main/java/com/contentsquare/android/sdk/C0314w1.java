package com.contentsquare.android.sdk;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0314w1 implements J7 {

    @NotNull
    public final C0305v1 a;

    public C0314w1(@NotNull C0305v1 c0305v1) {
        Intrinsics.checkNotNullParameter(c0305v1, "etrSessionEventTracker");
        this.a = c0305v1;
    }

    @Override // com.contentsquare.android.sdk.J7
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("etrs", String.valueOf(this.a.a));
    }
}
