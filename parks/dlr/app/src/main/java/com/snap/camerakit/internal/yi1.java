package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi1 implements pq2 {
    public static final yi1 a = new yi1();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "statuses");
        t7 t7Var = t7.a;
        if (me2.h(objArr, t7Var)) {
            return t7Var;
        }
        for (Object obj2 : objArr) {
            if (obj2 instanceof bb6) {
                return new bb6();
            }
        }
        return j16.a;
    }
}
