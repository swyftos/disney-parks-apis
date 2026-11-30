package com.snap.camerakit.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes31.dex */
public final class xc4 extends va0 {
    public final hv0 a;
    public final to0 b;

    public xc4(rk4 rk4Var, Type type, va0 va0Var, to0 to0Var) {
        this.a = new hv0(rk4Var, va0Var, type);
        this.b = to0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.N0();
            return null;
        }
        Collection collection = (Collection) this.b.a();
        yx4Var.U();
        while (yx4Var.q0()) {
            collection.add(this.a.b.a(yx4Var));
        }
        yx4Var.m0();
        return collection;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        if (collection == null) {
            jd0Var.X();
            return;
        }
        jd0Var.K();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.a.b(jd0Var, it.next());
        }
        jd0Var.Q();
    }
}
