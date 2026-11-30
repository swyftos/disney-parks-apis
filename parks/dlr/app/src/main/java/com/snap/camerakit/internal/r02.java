package com.snap.camerakit.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class r02 {
    public static final Type a;

    static {
        Type type = new pq1().b;
        vc0.i(type, "object : TypeToken<Map<String, Any>>() {}.type");
        a = type;
    }

    public static final e34 a(final gh ghVar) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.q02
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                r02.b(ghVar, oj5Var);
            }
        });
    }

    public static final void b(gh ghVar, oj5 oj5Var) {
        vc0.j(ghVar, "$resourceResolver");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        d04.b(bs3Var, ghVar);
        bs3Var.a(ghVar);
    }
}
