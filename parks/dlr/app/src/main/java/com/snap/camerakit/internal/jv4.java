package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jv4 {
    public static final my5 f;
    public final String a;
    public final py3 b;
    public final ko3 c;
    public final kq d;
    public final dj2 e;

    static {
        new fp1().a();
        f = new jq();
    }

    public jv4(String str, dj2 dj2Var, py3 py3Var, ko3 ko3Var, kq kqVar) {
        this.a = str;
        this.b = py3Var;
        this.c = ko3Var;
        this.d = kqVar;
        this.e = dj2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv4)) {
            return false;
        }
        jv4 jv4Var = (jv4) obj;
        return up3.p(this.a, jv4Var.a) && this.e.equals(jv4Var.e) && up3.p(this.b, jv4Var.b) && up3.p(this.c, jv4Var.c) && up3.p(this.d, jv4Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        py3 py3Var = this.b;
        return this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (py3Var != null ? py3Var.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
