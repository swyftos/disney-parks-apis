package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xn5 extends b92 implements hx, wh1 {
    public xn5() {
        super(zy1.a, hr5.class, "uri", "getUri()Lcom/snap/camerakit/common/Uri;", false);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        return f(obj);
    }

    @Override // com.snap.camerakit.internal.b92
    public final wh1 c() {
        ez1.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        boolean z = obj instanceof xn5;
        if (z) {
            xn5 xn5Var = (xn5) obj;
            return d().equals(xn5Var.d()) && this.d.equals(xn5Var.d) && this.e.equals(xn5Var.e) && vc0.f(this.b, xn5Var.b);
        }
        if (!z) {
            return false;
        }
        wh1 wh1VarC = this.a;
        if (wh1VarC == null) {
            wh1VarC = c();
            this.a = wh1VarC;
        }
        return obj.equals(wh1VarC);
    }

    public abstract gr f(Object obj);

    public final int hashCode() {
        return this.e.hashCode() + c21.a(this.d, d().hashCode() * 31, 31);
    }

    public final String toString() {
        wh1 wh1VarC = this.a;
        if (wh1VarC == null) {
            wh1VarC = c();
            this.a = wh1VarC;
        }
        return wh1VarC != this ? wh1VarC.toString() : ej1.a(new StringBuilder("property "), this.d, " (Kotlin reflection is not available)");
    }
}
