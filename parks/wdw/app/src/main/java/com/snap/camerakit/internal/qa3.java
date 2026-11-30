package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes31.dex */
public final class qa3 implements yd1 {
    public final pm0 a;

    public qa3(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        vc0.j(context, "context");
        return new zo2(new et4(new te2(Integer.valueOf(wl0.q.ThemeOverlay_CameraKit), context)));
    }
}
