package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ov0 implements tk0 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ va0 b;

    public ov0(Class cls, va0 va0Var) {
        this.a = cls;
        this.b = va0Var;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Class<?> cls = np5Var.a;
        if (this.a.isAssignableFrom(cls)) {
            return new al0(this, cls);
        }
        return null;
    }

    public final String toString() {
        return "Factory[typeHierarchy=" + this.a.getName() + ",adapter=" + this.b + "]";
    }
}
