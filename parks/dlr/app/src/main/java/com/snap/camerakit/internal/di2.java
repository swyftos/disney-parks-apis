package com.snap.camerakit.internal;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class di2 {
    public static final Object p = new Object();
    public static final Object q = new Object();
    public static final jv4 r;
    public static final my5 s;
    public Object a = p;
    public jv4 b = r;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public ko3 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        fp1 fp1Var = new fp1();
        fp1Var.a = "com.google.android.exoplayer2.Timeline";
        fp1Var.b = Uri.EMPTY;
        r = fp1Var.a();
        s = new jq();
    }

    public final di2 a(Object obj, jv4 jv4Var, long j, long j2, long j3, boolean z, boolean z2, ko3 ko3Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        if (jv4Var == null) {
            jv4Var = r;
        }
        this.b = jv4Var;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z;
        this.g = z2;
        this.h = ko3Var != null;
        this.i = ko3Var;
        this.k = j4;
        this.l = j5;
        this.m = i;
        this.n = i2;
        this.o = j6;
        this.j = false;
        return this;
    }

    public final boolean b() {
        boolean z = this.h;
        ko3 ko3Var = this.i;
        if (z == (ko3Var != null)) {
            return ko3Var != null;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && di2.class.equals(obj.getClass())) {
            di2 di2Var = (di2) obj;
            if (up3.p(this.a, di2Var.a) && up3.p(this.b, di2Var.b) && up3.p(null, null) && up3.p(this.i, di2Var.i) && this.c == di2Var.c && this.d == di2Var.d && this.e == di2Var.e && this.f == di2Var.f && this.g == di2Var.g && this.j == di2Var.j && this.k == di2Var.k && this.l == di2Var.l && this.m == di2Var.m && this.n == di2Var.n && this.o == di2Var.o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER) * 31)) * 961;
        ko3 ko3Var = this.i;
        int iHashCode2 = ko3Var == null ? 0 : ko3Var.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
