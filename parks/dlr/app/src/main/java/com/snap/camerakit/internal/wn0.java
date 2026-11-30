package com.snap.camerakit.internal;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wn0 extends si {
    public final si a;
    public final /* synthetic */ ay0 b;

    public wn0(ay0 ay0Var, si siVar) {
        this.b = ay0Var;
        this.a = siVar;
    }

    @Override // com.snap.camerakit.internal.si
    public final void a(et etVar) {
        am1 am1Var = etVar.b;
        ub1 ub1Var = ay0.d;
        if (am1Var.a.get(ub1Var) != null) {
            throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
        }
        si siVar = this.a;
        am1 am1Var2 = am1.b;
        List list = etVar.a;
        am1 am1Var3 = etVar.b;
        o8 o8Var = etVar.c;
        am1Var3.getClass();
        ld0 ld0Var = new ld0(this.b);
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(ub1Var, ld0Var);
        for (Map.Entry entry : am1Var3.a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((ub1) entry.getKey(), entry.getValue());
            }
        }
        siVar.a(new et(list, new am1(identityHashMap), o8Var));
    }

    @Override // com.snap.camerakit.internal.si
    public final void b(lg2 lg2Var) {
        this.a.b(lg2Var);
        hj4 hj4Var = this.b.c;
        hj4Var.b(new Runnable() { // from class: com.snap.camerakit.internal.vn0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
        hj4Var.a();
    }

    public final /* synthetic */ void c() {
        ay0 ay0Var = this.b;
        ay0Var.b.b(new n30(ay0Var));
    }
}
