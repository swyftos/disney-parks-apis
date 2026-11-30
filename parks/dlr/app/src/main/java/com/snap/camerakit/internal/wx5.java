package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wx5 extends h4 {
    public final String a;
    public final int b;
    public final int c;
    public final n8 d;
    public final zr1 e;
    public final boolean f;

    public wx5(String str, int i, int i2, n8 n8Var, zr1 zr1Var, boolean z) {
        vc0.j(str, "text");
        vc0.j(n8Var, "keyboardType");
        vc0.j(zr1Var, "returnKeyType");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = n8Var;
        this.e = zr1Var;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx5)) {
            return false;
        }
        wx5 wx5Var = (wx5) obj;
        return vc0.f(this.a, wx5Var.a) && this.b == wx5Var.b && this.c == wx5Var.c && this.d == wx5Var.d && this.e == wx5Var.e && this.f == wx5Var.f;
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
        StringBuilder sb = new StringBuilder("KeyboardShown(text=");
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
