package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qq5 implements hx, com.snap.camerakit.a {
    public final dk0.t a;
    public final lj1 b = yc5.A0(qi1.a).y0();
    public final z40 c;
    public final z40 d;
    public final qj e;
    public final rg5 f;

    public qq5(dk0.t tVar) {
        this.a = tVar;
        m16 m16Var = m16.INSTANCE;
        this.c = new z40(m16Var);
        this.d = new z40(m16Var);
        this.e = ep4.a(new h34() { // from class: com.snap.camerakit.internal.nq5
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                qq5.h(this.a, guVar);
            }
        });
        this.f = new rg5(this);
    }

    public static final void f(com.snap.camerakit.a.a aVar, Closeable closeable, boolean z, gc0 gc0Var, qq5 qq5Var) throws IOException {
        vc0.j(aVar, "$input");
        vc0.j(closeable, "$inputCloseable");
        vc0.j(qq5Var, "this$0");
        fu0.a.a("DefaultLensAudioProcessor", "connectInput(" + aVar + "), close", new Object[0]);
        closeable.close();
        if (z) {
            Object obj = (gc0) qq5Var.c.a.get();
            if (obj == d04.DISPOSED) {
                obj = m16.INSTANCE;
            }
            if (vc0.f(gc0Var, obj)) {
                z40 z40Var = qq5Var.c;
                qj qjVar = qq5Var.e;
                qjVar.getClass();
                kr5 kr5Var = new kr5();
                qjVar.m(kr5Var);
                d04.b(z40Var.a, kr5Var);
            }
        }
    }

    public static final void g(qq5 qq5Var) {
        vc0.j(qq5Var, "this$0");
        qq5Var.b.a(qi1.a);
        z40 z40Var = qq5Var.c;
        d04.b(z40Var.a, m16.INSTANCE);
    }

    public static final void h(qq5 qq5Var, gu guVar) {
        vc0.j(qq5Var, "this$0");
        vc0.j(guVar, "emitter");
        d04.b((m9) guVar, ki1.b(qq5Var.a.a(qq5Var.f)));
    }

    public static final void i(final qq5 qq5Var, hm1 hm1Var, gu guVar) {
        vc0.j(qq5Var, "this$0");
        vc0.j(hm1Var, "$lensCoreAudioProcessor");
        vc0.j(guVar, "emitter");
        j95 j95VarI = gc0.i(new jz4() { // from class: com.snap.camerakit.internal.pq5
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                qq5.g(this.a);
            }
        });
        qj qjVar = qq5Var.e;
        qjVar.getClass();
        kr5 kr5Var = new kr5();
        qjVar.m(kr5Var);
        d04.b(qq5Var.c.a, kr5Var);
        d04.b((m9) guVar, new nj1(j95VarI, kr5Var));
        qq5Var.b.a(new fo(hm1Var));
    }

    public final Closeable connectInput(final com.snap.camerakit.a.a aVar) {
        final boolean z;
        vc0.j(aVar, "input");
        gc0 gc0Var = (gc0) this.c.a.get();
        if (gc0Var == d04.DISPOSED) {
            gc0Var = m16.INSTANCE;
        }
        final gc0 gc0Var2 = gc0Var;
        if (gc0Var2 == null || gc0Var2.o()) {
            z = false;
        } else {
            gc0Var2.c();
            z = true;
        }
        fu0.a.a("DefaultLensAudioProcessor", "connectInput(" + aVar + "), wasAttachedToSource = " + z, new Object[0]);
        final Closeable closeableConnectInput = this.f.connectInput(aVar);
        return new Closeable() { // from class: com.snap.camerakit.internal.oq5
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                qq5.f(aVar, closeableConnectInput, z, gc0Var2, this);
            }
        };
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ep4 a(final hm1 hm1Var) {
        vc0.j(hm1Var, "lensCoreAudioProcessor");
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.mq5
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                qq5.i(this.a, hm1Var, guVar);
            }
        });
    }
}
