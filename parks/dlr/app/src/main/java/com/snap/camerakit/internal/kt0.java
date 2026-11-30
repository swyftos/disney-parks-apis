package com.snap.camerakit.internal;

import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kt0 extends ec2 implements hc {
    public final /* synthetic */ hi1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt0(hi1 hi1Var) {
        super(0);
        this.b = hi1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Object systemService = this.b.getContext().getSystemService("input_method");
        vc0.g(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }
}
