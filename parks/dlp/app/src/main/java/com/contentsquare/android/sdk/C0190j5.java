package com.contentsquare.android.sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0190j5 extends Lambda implements Function1<G2, Boolean> {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190j5(int i) {
        super(1);
        this.a = i;
    }

    public final Object invoke(Object obj) {
        G2 g2 = (G2) obj;
        Intrinsics.checkNotNullParameter(g2, "jsonView");
        return Boolean.valueOf(g2.f.getInt("y") < this.a);
    }
}
