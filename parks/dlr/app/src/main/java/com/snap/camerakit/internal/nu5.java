package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nu5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f = null;

    public nu5(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu5)) {
            return false;
        }
        nu5 nu5Var = (nu5) obj;
        return vc0.f(this.a, nu5Var.a) && vc0.f(this.b, nu5Var.b) && vc0.f(this.c, nu5Var.c) && vc0.f(this.d, nu5Var.d) && vc0.f(this.e, nu5Var.e) && vc0.f(this.f, nu5Var.f);
    }

    public final int hashCode() {
        int iA = c21.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensExceptionInfo(exceptionName=");
        sb.append(this.a);
        sb.append(", exceptionReason=");
        sb.append(this.b);
        sb.append(", nativeBacktrace=");
        sb.append(this.c);
        sb.append(", lensId=");
        sb.append(this.d);
        sb.append(", upcomingLensId=");
        sb.append(this.e);
        sb.append(", captureSessionId=");
        return vd5.a(sb, this.f, ')');
    }
}
