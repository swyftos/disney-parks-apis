package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qn1 extends t72 {
    public final String a;
    public final int b;
    public final int c;
    public final vb6 d;
    public final yh1 e;
    public final boolean f;

    public qn1(String str, int i, int i2, vb6 vb6Var, yh1 yh1Var, boolean z) {
        vc0.j(str, "text");
        vc0.j(vb6Var, "keyboardType");
        vc0.j(yh1Var, "returnKeyType");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = vb6Var;
        this.e = yh1Var;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn1)) {
            return false;
        }
        qn1 qn1Var = (qn1) obj;
        return vc0.f(this.a, qn1Var.a) && this.b == qn1Var.b && this.c == qn1Var.c && this.d == qn1Var.d && this.e == qn1Var.e && this.f == qn1Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + xn2.a(this.c, xn2.a(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31;
        boolean z = this.f;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyboardRequested(text=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", keyboardType=");
        sb.append(this.d);
        sb.append(", returnKeyType=");
        sb.append(this.e);
        sb.append(", enablePreview=");
        return t42.a(sb, this.f, ')');
    }
}
