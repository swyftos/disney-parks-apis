package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class y4 extends p305x4.a {
    public static final Parcelable.Creator<y4> CREATOR = new z4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f30396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f30397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f30400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f30401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f30402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public final long f30403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f30404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f30405n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f30406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f30407p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f30408q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Boolean f30409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f30410s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f30411t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f30412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f30413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f30414w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f30415x;

    y4(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, List list, String str8, String str9, String str10, String str11) {
        C2608m.f(str);
        this.f30392a = str;
        this.f30393b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f30394c = str3;
        this.f30401j = j10;
        this.f30395d = str4;
        this.f30396e = j11;
        this.f30397f = j12;
        this.f30398g = str5;
        this.f30399h = z10;
        this.f30400i = z11;
        this.f30402k = str6;
        this.f30403l = 0L;
        this.f30404m = j14;
        this.f30405n = i10;
        this.f30406o = z12;
        this.f30407p = z13;
        this.f30408q = str7;
        this.f30409r = bool;
        this.f30410s = j15;
        this.f30411t = list;
        this.f30412u = null;
        this.f30413v = str9;
        this.f30414w = str10;
        this.f30415x = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f30392a, false);
        p305x4.b.u(parcel, 3, this.f30393b, false);
        p305x4.b.u(parcel, 4, this.f30394c, false);
        p305x4.b.u(parcel, 5, this.f30395d, false);
        p305x4.b.q(parcel, 6, this.f30396e);
        p305x4.b.q(parcel, 7, this.f30397f);
        p305x4.b.u(parcel, 8, this.f30398g, false);
        p305x4.b.c(parcel, 9, this.f30399h);
        p305x4.b.c(parcel, 10, this.f30400i);
        p305x4.b.q(parcel, 11, this.f30401j);
        p305x4.b.u(parcel, 12, this.f30402k, false);
        p305x4.b.q(parcel, 13, this.f30403l);
        p305x4.b.q(parcel, 14, this.f30404m);
        p305x4.b.n(parcel, 15, this.f30405n);
        p305x4.b.c(parcel, 16, this.f30406o);
        p305x4.b.c(parcel, 18, this.f30407p);
        p305x4.b.u(parcel, 19, this.f30408q, false);
        p305x4.b.d(parcel, 21, this.f30409r, false);
        p305x4.b.q(parcel, 22, this.f30410s);
        p305x4.b.w(parcel, 23, this.f30411t, false);
        p305x4.b.u(parcel, 24, this.f30412u, false);
        p305x4.b.u(parcel, 25, this.f30413v, false);
        p305x4.b.u(parcel, 26, this.f30414w, false);
        p305x4.b.u(parcel, 27, this.f30415x, false);
        p305x4.b.b(parcel, iA);
    }

    y4(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, List list, String str8, String str9, String str10, String str11) {
        this.f30392a = str;
        this.f30393b = str2;
        this.f30394c = str3;
        this.f30401j = j12;
        this.f30395d = str4;
        this.f30396e = j10;
        this.f30397f = j11;
        this.f30398g = str5;
        this.f30399h = z10;
        this.f30400i = z11;
        this.f30402k = str6;
        this.f30403l = j13;
        this.f30404m = j14;
        this.f30405n = i10;
        this.f30406o = z12;
        this.f30407p = z13;
        this.f30408q = str7;
        this.f30409r = bool;
        this.f30410s = j15;
        this.f30411t = list;
        this.f30412u = str8;
        this.f30413v = str9;
        this.f30414w = str10;
        this.f30415x = str11;
    }
}
