package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ag5 extends sb0 {
    public final d65 a;
    public final String b;
    public final String c;
    public final long d;

    public ag5(d65 d65Var, String str, String str2, long j) {
        vc0.j(d65Var, "level");
        vc0.j(str2, "message");
        this.a = d65Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag5)) {
            return false;
        }
        ag5 ag5Var = (ag5) obj;
        return this.a == ag5Var.a && vc0.f(this.b, ag5Var.b) && vc0.f(this.c, ag5Var.c) && this.d == ag5Var.d;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Log(level=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", timestamp=");
        return w95.a(sb, this.d, ')');
    }
}
