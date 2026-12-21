package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0243l8 extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ View a;
    public final /* synthetic */ Runnable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0243l8(View view, RunnableC0253m8 runnableC0253m8) {
        super(1);
        this.a = view;
        this.b = runnableC0253m8;
    }

    public final Object invoke(Object obj) {
        this.a.removeCallbacks(this.b);
        return Unit.INSTANCE;
    }
}
