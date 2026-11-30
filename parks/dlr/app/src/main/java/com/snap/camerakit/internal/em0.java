package com.snap.camerakit.internal;

import android.content.res.Resources;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class em0 implements com.snap.camerakit.c, qo2, gc0 {
    public final dk0.t a;
    public final cu0 b;
    public final wj3 c;
    public final Resources d;
    public final a5 e;
    public final z40 f = new z40(m16.INSTANCE);
    public final nj1 g = new nj1();
    public final f36 h = bd4.K(new f72() { // from class: com.snap.camerakit.internal.yl0
        @Override // com.snap.camerakit.internal.f72
        public final Object get() {
            return em0.a(this.a);
        }
    });

    public em0(dk0.t tVar, cu0 cu0Var, wj3 wj3Var, Resources resources, a5 a5Var) {
        this.a = tVar;
        this.b = cu0Var;
        this.c = wj3Var;
        this.d = resources;
        this.e = a5Var;
    }

    public static final qo2 a(em0 em0Var) {
        vc0.j(em0Var, "this$0");
        bd4 bd4Var = em0Var.b.d;
        bd4 bd4VarE = bd4.E(bd4.j0(qi1.a), em0Var.c.B().q0(k06.a));
        vc0.k(bd4Var, "source1");
        return bd4.u(va1.a, bd4VarE, bd4Var).S(new ba6(em0Var)).q0(new v6(em0Var)).r0().B0();
    }

    public static final void b() {
    }

    public static final void j(Consumer consumer, com.snap.camerakit.c.a.c cVar) {
        vc0.j(consumer, "$onResult");
        consumer.accept(cVar);
    }

    public static final void k(af1 af1Var, Consumer consumer, com.snap.camerakit.c.a.c cVar) throws IOException {
        vc0.j(af1Var, "$attachment");
        vc0.j(consumer, "$onResult");
        ((Closeable) af1Var.a).close();
        consumer.accept(cVar);
    }

    public static final void l(ik3 ik3Var, com.snap.camerakit.c.a.c cVar) {
        vc0.j(ik3Var, "$observer");
        vc0.i(cVar, "it");
        ik3Var.a(cVar);
    }

    public static final void n(Closeable closeable) throws IOException {
        vc0.j(closeable, "$attachment");
        closeable.close();
    }

    public static final void p() {
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.f.a);
        this.g.c();
    }

    public final Closeable connectInput(com.snap.camerakit.c.a aVar) {
        vc0.j(aVar, "input");
        return new Closeable() { // from class: com.snap.camerakit.internal.bm0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                em0.b();
            }
        };
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(final ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        final Closeable closeableA = this.a.a(new zb0(this, com.snap.camerakit.c.a.b.WHEN_DISMISSED_OR_MISSING, new Consumer() { // from class: com.snap.camerakit.internal.cm0
            public final void accept(Object obj) {
                em0.l(ik3Var, (com.snap.camerakit.c.a.c) obj);
            }
        }, com.snap.camerakit.c.a.c.a.a));
        ik3Var.c(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.dm0
            @Override // com.snap.camerakit.internal.jz4
            public final void run() throws IOException {
                em0.n(closeableA);
            }
        }));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.f.a.get()) && this.g.b;
    }

    public final Closeable observe(final Consumer consumer) {
        vc0.j(consumer, "onResult");
        Closeable closeableA = this.a.a(new zb0(this, com.snap.camerakit.c.a.b.NEVER, new Consumer() { // from class: com.snap.camerakit.internal.xl0
            public final void accept(Object obj) {
                em0.j(consumer, (com.snap.camerakit.c.a.c) obj);
            }
        }, com.snap.camerakit.c.a.c.c.a));
        this.g.a(ki1.b(closeableA));
        return closeableA;
    }

    public final void waitFor(com.snap.camerakit.c.a.b bVar, final Consumer consumer) {
        vc0.j(bVar, "requestUpdate");
        vc0.j(consumer, "onResult");
        final af1 af1Var = new af1();
        af1Var.a = new Closeable() { // from class: com.snap.camerakit.internal.zl0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                em0.p();
            }
        };
        Closeable closeableA = this.a.a(new zb0(this, bVar, new Consumer() { // from class: com.snap.camerakit.internal.am0
            public final void accept(Object obj) throws IOException {
                em0.k(af1Var, consumer, (com.snap.camerakit.c.a.c) obj);
            }
        }, com.snap.camerakit.c.a.c.c.a));
        af1Var.a = closeableA;
        z40 z40Var = this.f;
        d04.b(z40Var.a, ki1.b(closeableA));
    }
}
