package com.onetrust.otpublishers.headless.UI.fragment;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class t1 extends Lambda implements Function1<String, Boolean> {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(r1 r1Var) {
        super(1);
        this.a = r1Var;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "it");
        return Boolean.valueOf(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.a.b.getValue()).G(str));
    }
}
