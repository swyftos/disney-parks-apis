package com.contentsquare.android.sdk;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0344w1 implements J7 {

    @NotNull
    public final C0335v1 a;

    public C0344w1(@NotNull C0335v1 c0335v1) {
        Intrinsics.checkNotNullParameter(c0335v1, "etrSessionEventTracker");
        this.a = c0335v1;
    }

    @Override // com.contentsquare.android.sdk.J7
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("etrs", String.valueOf(this.a.a));
    }
}
