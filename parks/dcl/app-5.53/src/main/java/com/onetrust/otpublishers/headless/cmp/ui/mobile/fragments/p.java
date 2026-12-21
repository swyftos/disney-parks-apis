package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class p extends Lambda implements Function1<String, Boolean> {
    public final /* synthetic */ n a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(n nVar) {
        super(1);
        this.a = nVar;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "it");
        return Boolean.valueOf(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.a.b.getValue()).a(str));
    }
}
