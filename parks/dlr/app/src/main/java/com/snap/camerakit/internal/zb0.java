package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zb0 implements com.snap.camerakit.c {
    public final /* synthetic */ em0 a;
    public final /* synthetic */ com.snap.camerakit.c.a.b b;
    public final /* synthetic */ Consumer c;
    public final /* synthetic */ com.snap.camerakit.c.a.c d;

    public zb0(em0 em0Var, com.snap.camerakit.c.a.b bVar, Consumer consumer, com.snap.camerakit.c.a.c cVar) {
        this.a = em0Var;
        this.b = bVar;
        this.c = consumer;
        this.d = cVar;
    }

    public static final void a() {
    }

    public final Closeable connectInput(com.snap.camerakit.c.a aVar) {
        vc0.j(aVar, "input");
        em0 em0Var = this.a;
        return ki1.c(em0Var.h.v0(new w10(em0Var, aVar, this.b, this.c, this.d)).i(oi4.d, oi4.e, oi4.c));
    }

    public final Closeable observe(Consumer consumer) {
        vc0.j(consumer, "onResult");
        return new Closeable() { // from class: com.snap.camerakit.internal.yb0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                zb0.a();
            }
        };
    }

    public final void waitFor(com.snap.camerakit.c.a.b bVar, Consumer consumer) {
        vc0.j(bVar, "requestUpdate");
        vc0.j(consumer, "onResult");
    }
}
