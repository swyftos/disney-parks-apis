package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hm4 extends sb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public hm4(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm4)) {
            return false;
        }
        hm4 hm4Var = (hm4) obj;
        return vc0.f(this.a, hm4Var.a) && vc0.f(this.b, hm4Var.b) && vc0.f(this.c, hm4Var.c) && vc0.f(this.d, hm4Var.d) && this.e == hm4Var.e;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + c21.a(this.d, c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo(model=");
        sb.append(this.a);
        sb.append(", manufacturer=");
        sb.append(this.b);
        sb.append(", brand=");
        sb.append(this.c);
        sb.append(", board=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return w95.a(sb, this.e, ')');
    }
}
