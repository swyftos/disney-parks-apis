package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v00 implements tk0 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ va0 c;

    public v00(Class cls, Class cls2, va0 va0Var) {
        this.a = cls;
        this.b = cls2;
        this.c = va0Var;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Class cls = np5Var.a;
        if (cls == this.a || cls == this.b) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
    }
}
