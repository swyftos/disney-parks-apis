package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z70 implements pq2 {
    public final gs4 a;

    public z70(gs4 gs4Var) {
        this.a = gs4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 3) {
            return this.a.b(objArr[0], objArr[1], objArr[2]);
        }
        throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
    }
}
