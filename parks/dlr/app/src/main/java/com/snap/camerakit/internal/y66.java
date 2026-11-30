package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y66 implements d03 {
    public final fk1 a;
    public final bd4 b;
    public final Consumer c;

    public y66(fk1 fk1Var, bd4 bd4Var, Consumer consumer) {
        this.a = fk1Var;
        this.b = bd4Var;
        this.c = consumer;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        d83 d83VarQ0 = bd4.u(va1.a, bd4.E(bd4.j0(o00.g), this.b), this.a).q0(ad5.a).q0(zm5.a);
        final Consumer consumer = this.c;
        return d83VarQ0.i(new mo2() { // from class: com.snap.camerakit.internal.ex5
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((di3) obj);
            }
        }, oi4.e, oi4.c);
    }
}
