package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vz4 extends bd4 {
    public final Collection a;

    public vz4(Collection collection) {
        this.a = collection;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            Iterator it = this.a.iterator();
            try {
                if (!it.hasNext()) {
                    ik3Var.c(m16.INSTANCE);
                    ik3Var.a();
                    return;
                }
                wp4 wp4Var = new wp4(ik3Var, it);
                ik3Var.c(wp4Var);
                if (wp4Var.d) {
                    return;
                }
                wp4Var.b();
            } catch (Throwable th) {
                lc4.a(th);
                ik3Var.c(m16.INSTANCE);
                ik3Var.a(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th2);
        }
    }
}
