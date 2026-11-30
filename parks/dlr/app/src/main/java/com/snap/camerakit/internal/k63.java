package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k63 {
    public final long a;
    public final pw2 b;
    public final String c;

    public k63(long j, pw2 pw2Var, String str) {
        vc0.j(pw2Var, "level");
        vc0.j(str, "message");
        this.a = j;
        this.b = pw2Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k63)) {
            return false;
        }
        k63 k63Var = (k63) obj;
        return this.a == k63Var.a && this.b == k63Var.b && vc0.f(this.c, k63Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeLog(timestamp=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", message=");
        return vd5.a(sb, this.c, ')');
    }
}
