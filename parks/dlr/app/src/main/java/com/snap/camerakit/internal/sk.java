package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sk implements mo2 {
    public static final sk a = new sk();

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        View view = (View) y56Var.a;
        Integer num = (Integer) y56Var.b;
        vc0.i(num, "visibility");
        view.setVisibility(num.intValue());
    }
}
