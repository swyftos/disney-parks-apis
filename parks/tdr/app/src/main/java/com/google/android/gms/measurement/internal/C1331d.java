package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1331d extends p074y4.a {
    public static final Parcelable.Creator<C1331d> CREATOR = new C1337e();
    public String a;
    public String b;
    public p4 c;
    public long d;
    public boolean e;
    public String f;
    public final C1423v g;
    public long h;
    public C1423v i;
    public final long j;
    public final C1423v k;

    C1331d(C1331d c1331d) {
        C0819m.l(c1331d);
        this.a = c1331d.a;
        this.b = c1331d.b;
        this.c = c1331d.c;
        this.d = c1331d.d;
        this.e = c1331d.e;
        this.f = c1331d.f;
        this.g = c1331d.g;
        this.h = c1331d.h;
        this.i = c1331d.i;
        this.j = c1331d.j;
        this.k = c1331d.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.s(parcel, 4, this.c, i, false);
        p074y4.b.q(parcel, 5, this.d);
        p074y4.b.c(parcel, 6, this.e);
        p074y4.b.u(parcel, 7, this.f, false);
        p074y4.b.s(parcel, 8, this.g, i, false);
        p074y4.b.q(parcel, 9, this.h);
        p074y4.b.s(parcel, 10, this.i, i, false);
        p074y4.b.q(parcel, 11, this.j);
        p074y4.b.s(parcel, 12, this.k, i, false);
        p074y4.b.b(parcel, iA);
    }

    C1331d(String str, String str2, p4 p4Var, long j, boolean z, String str3, C1423v c1423v, long j2, C1423v c1423v2, long j3, C1423v c1423v3) {
        this.a = str;
        this.b = str2;
        this.c = p4Var;
        this.d = j;
        this.e = z;
        this.f = str3;
        this.g = c1423v;
        this.h = j2;
        this.i = c1423v2;
        this.j = j3;
        this.k = c1423v3;
    }
}
