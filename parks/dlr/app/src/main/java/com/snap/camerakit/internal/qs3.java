package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qs3 extends bd4 {
    public final Object[] a;

    public qs3(Object[] objArr) {
        this.a = objArr;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        Object[] objArr = this.a;
        xi3 xi3Var = new xi3(ik3Var, objArr);
        ik3Var.c(xi3Var);
        if (xi3Var.d) {
            return;
        }
        int length = objArr.length;
        for (int i = 0; i < length && !xi3Var.e; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                xi3Var.a.a((Throwable) new NullPointerException(ax3.a("The element at index ", i, " is null")));
                return;
            }
            xi3Var.a.a(obj);
        }
        if (xi3Var.e) {
            return;
        }
        xi3Var.a.a();
    }
}
