package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z42 extends ae2 {
    public final ArrayList b;

    public z42(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        try {
            Iterator it = this.b.iterator();
            try {
                if (!it.hasNext()) {
                    ku3Var.d(bd0.INSTANCE);
                    ku3Var.a();
                } else if (ku3Var instanceof o91) {
                    ku3Var.d(new rk1((o91) ku3Var, it));
                } else {
                    ku3Var.d(new nu1(ku3Var, it));
                }
            } catch (Throwable th) {
                lc4.a(th);
                ku3Var.d(bd0.INSTANCE);
                ku3Var.a(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th2);
        }
    }
}
