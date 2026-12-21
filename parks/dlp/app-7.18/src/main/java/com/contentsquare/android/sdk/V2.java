package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class V2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ W2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V2(W2 w2) {
        super(0);
        this.a = w2;
    }

    public final Object invoke() {
        DialogFragmentC0146c1 dialogFragmentC0146c1 = this.a.d;
        if (dialogFragmentC0146c1 != null) {
            dialogFragmentC0146c1.dismiss();
        }
        return Unit.INSTANCE;
    }
}
