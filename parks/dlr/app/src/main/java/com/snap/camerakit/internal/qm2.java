package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qm2 implements pq2 {
    public final /* synthetic */ fj a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ qe2 c;

    public qm2(fj fjVar, qe2 qe2Var, AtomicBoolean atomicBoolean) {
        this.a = fjVar;
        this.b = atomicBoolean;
        this.c = qe2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        Set setG = this.a.g();
        ArrayList arrayList = new ArrayList(setG.size());
        Iterator it = setG.iterator();
        while (it.hasNext()) {
            arrayList.add(((j40) it.next()).a);
        }
        Set setR = wy4.r(arrayList);
        return this.b.get() ? new ut3(this.c.a(), setR, ((a52) this.c).b) : new bk3(setR);
    }
}
