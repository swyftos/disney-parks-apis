package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ms4 implements yd1 {
    public final po3 a;
    public final yd1 b;
    public final yd1 c;

    public ms4(po3 po3Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = po3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.c((jv1) this.a.get(), (nj1) this.b.get(), (Extension.Registry) this.c.get());
    }
}
