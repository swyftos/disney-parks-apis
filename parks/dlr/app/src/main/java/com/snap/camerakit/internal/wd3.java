package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wd3 implements ik2 {
    public final b56 a;
    public final d83 b;
    public final Consumer c;
    public final ik2 d;
    public final bu3 e;
    public final ow2 f;
    public final mo2 g;
    public final fk1 h;

    public wd3(qy2 qy2Var, b56 b56Var, d83 d83Var, Consumer consumer, hx hxVar, ik2 ik2Var) {
        bd4 bd4VarE;
        vc0.j(qy2Var, "lensCore");
        vc0.j(b56Var, "lensRepository");
        vc0.j(consumer, "errorHandler");
        vc0.j(hxVar, "uriParser");
        this.a = b56Var;
        this.b = d83Var;
        this.c = consumer;
        this.d = ik2Var;
        x53 x53VarJ = x53.J();
        x53VarJ.L();
        final g91 g91Var = new g91(x53VarJ);
        bd4 bd4VarC = qy2Var.h().c();
        e34 e34VarR = bd4.r(new u0() { // from class: com.snap.camerakit.internal.ud3
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                wd3.a(oj5Var);
            }
        });
        vc0.k(bd4VarC, "source1");
        ae2 ae2VarN = bd4.u(va1.a, e34VarR, bd4VarC).n(sv3.LATEST);
        lz1 lz1Var = new lz1(this);
        ae2VarN.getClass();
        bu3 bu3Var = new bu3(new il1(ae2VarN, new rl3(bi.a), lz1Var).v(), 0L, TimeUnit.NANOSECONDS, null);
        this.e = bu3Var;
        this.f = (ow2) bu3Var.h(oi4.d, oi4.e, oi4.c);
        this.g = new mo2() { // from class: com.snap.camerakit.internal.vd3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                g91Var.a((wb0) obj);
            }
        };
        v33 v33Var = new v33(this);
        int i = ae2.a;
        this.h = new vj5(g91Var.o(v33Var, i, i)).w((ik2Var == null || (bd4VarE = ik2Var.e()) == null) ? lt5.a : bd4VarE).t0();
    }

    public static final void a(oj5 oj5Var) {
        vc0.j(oj5Var, "emitter");
        nj1 nj1Var = new nj1();
        bs3 bs3Var = (bs3) oj5Var;
        d04.b(bs3Var, nj1Var);
        bs3Var.a(nj1Var);
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
        ow2 ow2Var = this.f;
        ow2Var.getClass();
        xc1.a(ow2Var);
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        return rn.r(wb0Var.c, "app://remote-api/performApiRequest", false);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f.o();
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return this.h;
    }
}
