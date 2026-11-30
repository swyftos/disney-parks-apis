package com.onetrust.otpublishers.headless.UI.fragment;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class m extends Lambda implements Function1<String, Boolean> {
    public final /* synthetic */ C0215k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C0215k c0215k) {
        super(1);
        this.a = c0215k;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "it");
        return Boolean.valueOf(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.a.b.getValue()).a(str));
    }
}
