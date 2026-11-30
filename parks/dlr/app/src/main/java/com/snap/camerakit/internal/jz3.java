package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jz3 extends sb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public jz3(String str, String str2, String str3, String str4, long j) {
        vc0.j(str3, "apiToken");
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
        if (!(obj instanceof jz3)) {
            return false;
        }
        jz3 jz3Var = (jz3) obj;
        return vc0.f(this.a, jz3Var.a) && vc0.f(this.b, jz3Var.b) && vc0.f(this.c, jz3Var.c) && vc0.f(this.d, jz3Var.d) && this.e == jz3Var.e;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.e;
    }

    public final int hashCode() {
        int iA = c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return Long.hashCode(this.e) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraKitInfo(sessionId=");
        sb.append(this.a);
        sb.append(", userAgent=");
        sb.append(this.b);
        sb.append(", apiToken=");
        sb.append(this.c);
        sb.append(", appVendorId=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return w95.a(sb, this.e, ')');
    }
}
