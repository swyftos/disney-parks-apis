package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f60 implements pq2 {
    public final /* synthetic */ uk1 a;

    public f60(uk1 uk1Var) {
        this.a = uk1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object obj2;
        st stVar;
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        uk1 uk1Var = this.a;
        AtomicReference atomicReference = uk1Var.f;
        st stVar2 = rs1.a;
        do {
            obj2 = atomicReference.get();
            stVar = (st) obj2;
            if (stVar == rs1.a || !vc0.f(stVar.a, qy2Var)) {
                stVar = new st(qy2Var, new fj(qy2Var.h(), uk1Var.a, uk1Var.b));
            }
        } while (!a0.d1.a(atomicReference, obj2, stVar));
        this.a.e.a(stVar);
        return new wv(qy2Var, stVar);
    }
}
