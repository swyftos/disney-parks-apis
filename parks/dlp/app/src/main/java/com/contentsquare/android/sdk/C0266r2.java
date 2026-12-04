package com.contentsquare.android.sdk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0266r2 extends Lambda implements Function0<L4> {
    public final /* synthetic */ boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0266r2(boolean z) {
        super(0);
        this.a = z;
    }

    public final Object invoke() {
        return this.a ? L4.PROPAGATE_STOP : L4.EVALUATE;
    }
}
