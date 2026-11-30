package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uk1 implements zq4, sr {
    public final b56 a;
    public final y22 b;
    public final lj1 c;
    public final fk1 d;
    public final lj1 e;
    public final AtomicReference f;
    public final AtomicInteger g;
    public final fk1 h;
    public final s91 i;

    public uk1(b56 b56Var, y22 y22Var, r8 r8Var, r8 r8Var2) {
        vc0.j(y22Var, "lifecycleScheduler");
        vc0.j(r8Var, "currentTimeClock");
        vc0.j(r8Var2, "wallClock");
        this.a = b56Var;
        this.b = y22Var;
        lj1 lj1VarA = l15.a();
        this.c = lj1VarA;
        fk1 fk1VarB0 = lj1VarA.f(d30.a, jl.a).r0().B0();
        this.d = fk1VarB0;
        lj1 lj1VarA2 = l15.a();
        this.e = lj1VarA2;
        this.f = new AtomicReference(rs1.a);
        this.g = new AtomicInteger(0);
        ep2 ep2Var = ep2.a;
        this.h = lj1VarA2.w(bd4.x(fk1VarB0.v0(ep2Var), lj1VarA2.v0(qq0.a).v0(ep2Var)).t0().v0(ep2Var)).f0().v0(new na1(this)).r0().B0();
        this.i = new s91(dg4.a.o(new jz4() { // from class: com.snap.camerakit.internal.tk1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                uk1.b(this.a);
            }
        }).t0());
    }

    public static final void b(uk1 uk1Var) {
        Object obj;
        st stVar;
        vc0.j(uk1Var, "this$0");
        AtomicReference atomicReference = uk1Var.f;
        do {
            obj = atomicReference.get();
            stVar = rs1.a;
        } while (!a0.d1.a(atomicReference, obj, stVar));
        uk1Var.e.a(stVar);
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        int iHashCode = bd4Var.hashCode();
        if (this.g.compareAndSet(0, iHashCode) || this.g.compareAndSet(iHashCode, iHashCode)) {
            return bd4Var.q0(new f60(this)).s0(new dg0(this));
        }
        throw new IllegalStateException("This transformer can be applied only to a single Observable<LensCore> instance!");
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        final lj1 lj1Var = this.c;
        return new mo2() { // from class: com.snap.camerakit.internal.sk1
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((qe2) obj);
            }
        };
    }
}
