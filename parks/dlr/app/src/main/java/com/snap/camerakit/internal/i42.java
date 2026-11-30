package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i42 {
    public static final i42 q = new i42(Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, null, -1, false, null, null, null, null, false, false, false, false, false, false, false);
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    public i42(String str, String str2, String str3, long j, boolean z, String str4, String str5, String str6, String str7, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        vc0.j(str, "apiToken");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.p = z8;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i42)) {
            return false;
        }
        i42 i42Var = (i42) obj;
        return vc0.f(this.a, i42Var.a) && vc0.f(this.b, i42Var.b) && vc0.f(this.c, i42Var.c) && this.d == i42Var.d && this.e == i42Var.e && vc0.f(this.f, i42Var.f) && vc0.f(this.g, i42Var.g) && vc0.f(this.h, i42Var.h) && vc0.f(this.i, i42Var.i) && this.j == i42Var.j && this.k == i42Var.k && this.l == i42Var.l && this.m == i42Var.m && this.n == i42Var.n && this.o == i42Var.o && this.p == i42Var.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iA = zj1.a(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        boolean z = this.e;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iA + r2) * 31;
        String str3 = this.f;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z2 = this.j;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (iHashCode6 + r3) * 31;
        boolean z3 = this.k;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int i3 = (i2 + r4) * 31;
        boolean z4 = this.l;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i4 = (i3 + r5) * 31;
        boolean z5 = this.m;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int i5 = (i4 + r6) * 31;
        boolean z6 = this.n;
        ?? r7 = z6;
        if (z6) {
            r7 = 1;
        }
        int i6 = (i5 + r7) * 31;
        boolean z7 = this.o;
        ?? r8 = z7;
        if (z7) {
            r8 = 1;
        }
        int i7 = (i6 + r8) * 31;
        boolean z8 = this.p;
        return i7 + (z8 ? 1 : z8);
    }

    public final String toString() {
        return "ApplicationInfo(apiToken=" + this.a + ", packageName=" + this.b + ", versionName=" + this.c + ", versionCode=" + this.d + ", isDebuggable=" + this.e + ", remoteServiceGateway=" + this.f + ", remoteServiceAuthority=" + this.g + ", remoteAccessToken=" + this.h + ", remoteRouteTag=" + this.i + ", bypassLegalPrompt=" + this.j + ", bypassWatermark=" + this.k + ", enableDiagnostics=" + this.l + ", forceChildrenProtectionActRestriction=" + this.m + ", bypassRemoteServiceTransportSecurity=" + this.n + ", forceAppVendorId=" + this.o + ", enableInternalCofConfigs=" + this.p + ')';
    }
}
