package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Q6 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function0<Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q6(com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.b bVar) {
        super(0);
        this.a = bVar;
    }

    public final Object invoke() {
        this.a.invoke();
        return Unit.INSTANCE;
    }
}
