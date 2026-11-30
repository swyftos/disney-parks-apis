package com.snap.camerakit.internal;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ku1 extends va0 {
    public static final ok1 c = new ok1();
    public final Class a;
    public final hv0 b;

    public ku1(rk4 rk4Var, va0 va0Var, Class cls) {
        this.b = new hv0(rk4Var, va0Var, cls);
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        yx4Var.P();
        while (yx4Var.n0()) {
            arrayList.add(this.b.b.a(yx4Var));
        }
        yx4Var.d0();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        if (obj == null) {
            jd0Var.W();
            return;
        }
        jd0Var.K();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.b(jd0Var, Array.get(obj, i));
        }
        jd0Var.P();
    }
}
