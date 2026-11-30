package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t23 extends c5 {
    public final String a;
    public final String b;
    public final double c;
    public final long d;

    public t23(String str, String str2, double d, long j) {
        vc0.j(str, "lensId");
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t23)) {
            return false;
        }
        t23 t23Var = (t23) obj;
        return vc0.f(this.a, t23Var.a) && vc0.f(this.b, t23Var.b) && Double.compare(this.c, t23Var.c) == 0 && this.d == t23Var.d;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Long.hashCode(this.d) + c80.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensSpin(lensId=");
        sb.append(this.a);
        sb.append(", lensGroupId=");
        sb.append(this.b);
        sb.append(", viewTimeSeconds=");
        sb.append(this.c);
        sb.append(", timestamp=");
        return w95.a(sb, this.d, ')');
    }
}
