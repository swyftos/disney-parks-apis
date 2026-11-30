package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p00 extends va0 {
    public final /* synthetic */ va0 a;

    public p00(va0 va0Var) {
        this.a = va0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return this.a.a(yx4Var);
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        if (obj == null) {
            jd0Var.W();
        } else {
            this.a.b(jd0Var, obj);
        }
    }
}
