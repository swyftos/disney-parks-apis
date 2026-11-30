package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k93 {
    public static final e34 a(final hc hcVar, final Object obj) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.h93
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                k93.e(hcVar, obj, oj5Var);
            }
        });
    }

    public static final bd4 b(bd4 bd4Var, bd4 bd4Var2) {
        return bd4.u(new n3() { // from class: com.snap.camerakit.internal.i93
            @Override // com.snap.camerakit.internal.n3
            public final Object a(Object obj, Object obj2) {
                return k93.d(obj, obj2);
            }
        }, bd4Var2, bd4Var);
    }

    public static final bd4 c(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return lt5.a;
        }
        bd4 bd4VarB0 = bd4.b0((qo2) it.next());
        if (it.hasNext()) {
            bd4VarB0 = bd4VarB0.r0().B0();
            bd4 bd4VarM = bd4VarB0;
            while (it.hasNext()) {
                bd4VarM = bd4.b0((qo2) it.next()).r0().B0().M(bd4VarM);
                bd4VarB0 = bd4VarB0.w(bd4VarM);
            }
        }
        return bd4VarB0;
    }

    public static final y56 d(Object obj, Object obj2) {
        vc0.j(obj, "f");
        vc0.j(obj2, "s");
        return new y56(obj, obj2);
    }

    public static final void e(hc hcVar, Object obj, oj5 oj5Var) {
        vc0.j(hcVar, "$disposableProvider");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        d04.b(bs3Var, (gc0) hcVar.a());
        if (obj != null) {
            bs3Var.a(obj);
        }
    }

    public static final o60 f(bd4 bd4Var, bd4 bd4Var2) {
        return bd4Var.h(bd4Var2, new n3() { // from class: com.snap.camerakit.internal.j93
            @Override // com.snap.camerakit.internal.n3
            public final Object a(Object obj, Object obj2) {
                return k93.g(obj, obj2);
            }
        });
    }

    public static final y56 g(Object obj, Object obj2) {
        vc0.j(obj, "f");
        vc0.j(obj2, "s");
        return new y56(obj, obj2);
    }
}
