package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wq4 implements d56, nf2 {
    public final y22 a;
    public final int b;
    public final ti1 c;
    public int d;
    public final /* synthetic */ s46 e;

    public wq4(int i, s46 s46Var, y22 y22Var, u05 u05Var) {
        this.e = s46Var;
        vc0.j(y22Var, "scheduler");
        ti1 ti1Var = new ti1(u05Var);
        this.a = y22Var;
        this.b = i;
        this.c = ti1Var;
        if (y22Var instanceof fo3) {
            throw new IllegalArgumentException("TrampolineScheduler and ImmediateThinScheduler will not work with timing operations and can cause deadlocks.");
        }
        this.d = 1;
    }

    public static final mx3 d(wq4 wq4Var, AtomicBoolean atomicBoolean, ae2 ae2Var) {
        vc0.j(wq4Var, "this$0");
        vc0.j(atomicBoolean, "$disposed");
        vc0.j(ae2Var, "it");
        if (wq4Var.b > 0) {
            qs1 qs1Var = new qs1(wq4Var);
            ae2Var.getClass();
            ae2Var = new pl1(ae2Var, qs1Var);
        }
        c32 c32Var = new c32(wq4Var, atomicBoolean);
        int i = ae2.a;
        return ae2Var.o(c32Var, i, i);
    }

    public static final void f(AtomicBoolean atomicBoolean) {
        vc0.j(atomicBoolean, "$disposed");
        atomicBoolean.set(true);
    }

    public static final void g(AtomicBoolean atomicBoolean) {
        vc0.j(atomicBoolean, "$disposed");
        atomicBoolean.set(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.d56
    public final dl1 a(wj3 wj3Var) {
        vc0.j(wj3Var, "upstream");
        return e(new kp2((wj3Var instanceof ns4 ? ((ns4) wj3Var).b() : new gb5(wj3Var)).C(this.e.a())));
    }

    @Override // com.snap.camerakit.internal.nf2
    public final mx3 b(ae2 ae2Var) {
        vc0.j(ae2Var, "upstream");
        return c(ae2Var.C(this.e.a()));
    }

    public final gu1 c(rg0 rg0Var) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return rg0Var.C(h(atomicBoolean)).j(oi4.d, new jz4() { // from class: com.snap.camerakit.internal.tq4
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                wq4.g(atomicBoolean);
            }
        });
    }

    public final pu5 e(kp2 kp2Var) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return new kp2(kp2Var.b().C(h(atomicBoolean))).q(new jz4() { // from class: com.snap.camerakit.internal.uq4
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                wq4.f(atomicBoolean);
            }
        });
    }

    public final pq2 h(final AtomicBoolean atomicBoolean) {
        return new pq2() { // from class: com.snap.camerakit.internal.vq4
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj) {
                return wq4.d(this.a, atomicBoolean, (ae2) obj);
            }
        };
    }
}
