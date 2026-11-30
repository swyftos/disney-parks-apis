package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nd3 extends va0 {
    public final to0 a;
    public final LinkedHashMap b;

    public nd3(to0 to0Var, LinkedHashMap linkedHashMap) {
        this.a = to0Var;
        this.b = linkedHashMap;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        Object objA = this.a.a();
        try {
            yx4Var.Y();
            while (yx4Var.n0()) {
                m33 m33Var = (m33) this.b.get(yx4Var.A0());
                if (m33Var == null || !m33Var.c) {
                    yx4Var.D();
                } else {
                    Object objA2 = m33Var.f.a(yx4Var);
                    if (objA2 != null || !m33Var.i) {
                        m33Var.d.set(objA, objA2);
                    }
                }
            }
            yx4Var.j0();
            return objA;
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (IllegalStateException e2) {
            throw new sr5(e2);
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        if (obj == null) {
            jd0Var.W();
            return;
        }
        jd0Var.O();
        try {
            for (m33 m33Var : this.b.values()) {
                if (m33Var.b && m33Var.d.get(obj) != obj) {
                    jd0Var.w(m33Var.a);
                    (m33Var.e ? m33Var.f : new hv0(m33Var.g, m33Var.f, m33Var.h.b)).b(jd0Var, m33Var.d.get(obj));
                }
            }
            jd0Var.Q();
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
