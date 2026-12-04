package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class y4 extends p074y4.a {
    public static final Parcelable.Creator<y4> CREATOR = new z4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final String k;

    @Deprecated
    public final long l;
    public final long m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Boolean r;
    public final long s;
    public final List t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;

    y4(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j9, int i, boolean z3, boolean z8, String str7, Boolean bool, long j10, List list, String str8, String str9, String str10, String str11) {
        C0819m.f(str);
        this.a = str;
        this.b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.c = str3;
        this.j = j;
        this.d = str4;
        this.e = j2;
        this.f = j3;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = 0L;
        this.m = j9;
        this.n = i;
        this.o = z3;
        this.p = z8;
        this.q = str7;
        this.r = bool;
        this.s = j10;
        this.t = list;
        this.u = null;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.u(parcel, 5, this.d, false);
        p074y4.b.q(parcel, 6, this.e);
        p074y4.b.q(parcel, 7, this.f);
        p074y4.b.u(parcel, 8, this.g, false);
        p074y4.b.c(parcel, 9, this.h);
        p074y4.b.c(parcel, 10, this.i);
        p074y4.b.q(parcel, 11, this.j);
        p074y4.b.u(parcel, 12, this.k, false);
        p074y4.b.q(parcel, 13, this.l);
        p074y4.b.q(parcel, 14, this.m);
        p074y4.b.n(parcel, 15, this.n);
        p074y4.b.c(parcel, 16, this.o);
        p074y4.b.c(parcel, 18, this.p);
        p074y4.b.u(parcel, 19, this.q, false);
        p074y4.b.d(parcel, 21, this.r, false);
        p074y4.b.q(parcel, 22, this.s);
        p074y4.b.w(parcel, 23, this.t, false);
        p074y4.b.u(parcel, 24, this.u, false);
        p074y4.b.u(parcel, 25, this.v, false);
        p074y4.b.u(parcel, 26, this.w, false);
        p074y4.b.u(parcel, 27, this.x, false);
        p074y4.b.b(parcel, iA);
    }

    y4(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j9, int i, boolean z3, boolean z8, String str7, Boolean bool, long j10, List list, String str8, String str9, String str10, String str11) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.j = j3;
        this.d = str4;
        this.e = j;
        this.f = j2;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = j4;
        this.m = j9;
        this.n = i;
        this.o = z3;
        this.p = z8;
        this.q = str7;
        this.r = bool;
        this.s = j10;
        this.t = list;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }
}
