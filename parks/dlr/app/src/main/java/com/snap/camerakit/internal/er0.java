package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class er0 extends ae2 {
    public final Object b;
    public final pq2 c;

    public er0(Object obj, pq2 pq2Var) {
        this.b = obj;
        this.c = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        try {
            Object objA = this.c.a(this.b);
            Objects.requireNonNull(objA, "The mapper returned a null Publisher");
            mx3 mx3Var = (mx3) objA;
            if (!(mx3Var instanceof f72)) {
                mx3Var.b(ku3Var);
                return;
            }
            try {
                Object obj = ((f72) mx3Var).get();
                if (obj != null) {
                    ku3Var.d(new c24(ku3Var, obj));
                } else {
                    ku3Var.d(bd0.INSTANCE);
                    ku3Var.a();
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
