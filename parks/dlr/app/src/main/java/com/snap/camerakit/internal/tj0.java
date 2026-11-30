package com.snap.camerakit.internal;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tj0 implements hw {
    public final /* synthetic */ hu0 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ hx f;

    public tj0(gb2 gb2Var, long j, hc hcVar, hu0 hu0Var, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = j;
        this.d = hcVar;
        this.e = obj;
        this.f = hxVar;
        this.a = hu0Var;
    }

    @Override // com.snap.camerakit.internal.hw
    public final void a(fg0 fg0Var) {
        kr5 kr5VarA;
        rq4 rq4Var = (rq4) fg0Var;
        if (d04.a((gc0) rq4Var.get())) {
            gb2.c(this.b, this.c);
            return;
        }
        if (d04.a((gc0) rq4Var.get())) {
            gb2.c(this.b, this.c);
            return;
        }
        gb2 gb2Var = this.b;
        ReentrantLock reentrantLock = gb2Var.f;
        long j = this.c;
        reentrantLock.lock();
        try {
            gy gyVar = (gy) gb2Var.g.get(Long.valueOf(j));
            reentrantLock.unlock();
            if (gyVar != null) {
                ou5 ou5VarW0 = new rq0(gyVar).w0(new oz(this.b, this.c, rq4Var, this.d, this.a, this.e, this.f));
                t90 t90Var = new t90(this.b, this.c);
                o62 o62Var = oi4.d;
                kr5VarA = rb4.a(ou5VarW0.i(o62Var, o62Var, oi4.c, t90Var));
            } else {
                kr5VarA = null;
            }
            d04.b(rq4Var, kr5VarA);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
