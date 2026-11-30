package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li0 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;

    public li0(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return tc.j((yq5) this.a.get(), (nj1) this.b.get(), (Extension.Registry) this.c.get());
    }
}
