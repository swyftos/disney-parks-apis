package com.contentsquare.android.sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0220j5 extends Lambda implements Function1<G2, Boolean> {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0220j5(int i) {
        super(1);
        this.a = i;
    }

    public final Object invoke(Object obj) {
        G2 g2 = (G2) obj;
        Intrinsics.checkNotNullParameter(g2, "jsonView");
        return Boolean.valueOf(g2.f.getInt("y") < this.a);
    }
}
