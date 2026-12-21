package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class O6 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ N6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O6(N6 n6) {
        super(0);
        this.a = n6;
    }

    public final Object invoke() {
        DialogFragmentC0146c1 dialogFragmentC0146c1 = this.a.c;
        if (dialogFragmentC0146c1 != null) {
            dialogFragmentC0146c1.dismiss();
        }
        return Unit.INSTANCE;
    }
}
