package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g extends Lambda implements Function1<List<? extends com.onetrust.otpublishers.headless.UI.DataModels.j>, Unit> {
    public final /* synthetic */ v2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(v2 v2Var) {
        super(1);
        this.a = v2Var;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        com.onetrust.otpublishers.headless.UI.adapter.s0 s0Var = this.a.n;
        if (s0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorAdapter");
            s0Var = null;
        }
        s0Var.submitList(list);
        return Unit.INSTANCE;
    }
}
