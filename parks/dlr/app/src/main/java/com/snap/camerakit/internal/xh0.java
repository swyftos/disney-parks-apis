package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xh0 implements pq2 {
    public final gc5 a;

    public xh0(gc5 gc5Var) {
        this.a = gc5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 4) {
            return this.a.a(objArr[0], objArr[1], objArr[2], objArr[3]);
        }
        throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
    }
}
