package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h63 implements com.snap.camerakit.f, d03 {
    public final dk0.t a;
    public final bd4 b;
    public final Consumer c;

    public h63(dk0.t tVar, bd4 bd4Var, Consumer consumer) {
        this.a = tVar;
        this.b = bd4Var;
        this.c = consumer;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return ki1.b(this.a.a(this));
    }

    public final Closeable connectInput(com.snap.camerakit.f.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4VarV0 = this.b.f0().v0(new hm2(aVar));
        final Consumer consumer = this.c;
        return ki1.c(bd4VarV0.i(new mo2() { // from class: com.snap.camerakit.internal.mw2
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((di3) obj);
            }
        }, oi4.e, oi4.c));
    }
}
