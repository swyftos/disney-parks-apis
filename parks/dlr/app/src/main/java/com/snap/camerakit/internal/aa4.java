package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa4 extends sb0 {
    public final String a;
    public final int b;
    public final long c;

    public aa4(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa4)) {
            return false;
        }
        aa4 aa4Var = (aa4) obj;
        return vc0.f(this.a, aa4Var.a) && this.b == aa4Var.b && this.c == aa4Var.c;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + xn2.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CpuInfo(tag=");
        sb.append(this.a);
        sb.append(", coresCount=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return w95.a(sb, this.c, ')');
    }
}
