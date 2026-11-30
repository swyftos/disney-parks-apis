package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pg3 implements com.snap.camerakit.h, d03, qo2 {
    public final dk0.t a;
    public final yc5 b = yc5.A0(dr3.a);

    public pg3(dk0.t tVar) {
        this.a = tVar;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return ki1.b(this.a.a(this));
    }

    public final Closeable connectInput(com.snap.camerakit.h.a aVar) {
        vc0.j(aVar, "input");
        final yc5 yc5Var = this.b;
        return aVar.a(new Consumer() { // from class: com.snap.camerakit.internal.og3
            public final void accept(Object obj) {
                yc5Var.a((com.snap.camerakit.h.a.b) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        this.b.d(ik3Var);
    }
}
