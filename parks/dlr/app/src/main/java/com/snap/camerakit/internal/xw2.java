package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xw2 implements pq2 {
    public final /* synthetic */ fj a;

    public xw2(fj fjVar) {
        this.a = fjVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qe2 qe2Var = (qe2) obj;
        vc0.j(qe2Var, "action");
        this.a.g.add(qe2Var.a());
        if (!(qe2Var instanceof ou1)) {
            if (!(qe2Var instanceof a52)) {
                throw new vh3();
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            b03 b03VarA = this.a.a.a();
            tb0 tb0VarA = qe2Var.a();
            ReentrantReadWriteLock.WriteLock writeLock = this.a.d.writeLock();
            vc0.i(writeLock, "lock.writeLock()");
            lc2 lc2Var = new lc2(this.a, qe2Var, atomicBoolean);
            st stVar = rs1.a;
            return b03VarA.b(tb0VarA, new r81(writeLock, ty0.b), new ui1(lc2Var, writeLock)).B().q0(new qm2(this.a, qe2Var, atomicBoolean));
        }
        Set setG = this.a.g();
        if (!setG.isEmpty()) {
            Iterator it = setG.iterator();
            while (it.hasNext()) {
                if (vc0.f(((j40) it.next()).a, qe2Var.a())) {
                    fu0.a.a("LensLayerLensCoreTransformer", "Layer " + qe2Var.a() + " is already applied, skipping apply action", new Object[0]);
                    return lt5.a;
                }
            }
        }
        return this.a.b.a(new dl5(qe2Var.a())).E(y7.a).f(new i81(this.a, qe2Var)).B().s0(new v22(this.a, qe2Var));
    }
}
