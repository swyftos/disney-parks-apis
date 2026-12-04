package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0213l8 extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ View a;
    public final /* synthetic */ Runnable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0213l8(View view, RunnableC0223m8 runnableC0223m8) {
        super(1);
        this.a = view;
        this.b = runnableC0223m8;
    }

    public final Object invoke(Object obj) {
        this.a.removeCallbacks(this.b);
        return Unit.INSTANCE;
    }
}
