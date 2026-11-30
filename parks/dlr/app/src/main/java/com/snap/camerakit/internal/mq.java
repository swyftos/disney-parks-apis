package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mq implements tk0 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ va0 b;

    public mq(Class cls, va0 va0Var) {
        this.a = cls;
        this.b = va0Var;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        if (np5Var.a == this.a) {
            return this.b;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.a.getName() + ",adapter=" + this.b + "]";
    }
}
