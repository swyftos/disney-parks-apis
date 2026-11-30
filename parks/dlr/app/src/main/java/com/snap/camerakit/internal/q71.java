package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q71 implements pq2 {
    public final /* synthetic */ xl2 a;

    public q71(xl2 xl2Var) {
        this.a = xl2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wu wuVar = (wu) obj;
        vc0.j(wuVar, "turnedOff");
        ss ssVar = this.a.a;
        String str = wuVar.a.a;
        ml5 ml5Var = (ml5) ssVar;
        vc0.j(str, "lensId");
        synchronized (ml5Var.b) {
            try {
                ArrayList arrayList = new ArrayList();
                for (ew2 ew2Var : ml5Var.b.values()) {
                    if (vc0.f(ew2Var.b.b, str)) {
                        z82 z82Var = ew2Var.c.g;
                        vc0.d(z82Var);
                        z82Var.d();
                        arrayList.add(ew2Var.a);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ml5Var.b.remove((String) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return u92.a;
    }
}
