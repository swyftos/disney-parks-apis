package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3120d extends p305x4.a {
    public static final Parcelable.Creator<C3120d> CREATOR = new C3126e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p4 f29894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3212v f29898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f29899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3212v f29900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f29901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3212v f29902k;

    C3120d(C3120d c3120d) {
        C2608m.l(c3120d);
        this.f29892a = c3120d.f29892a;
        this.f29893b = c3120d.f29893b;
        this.f29894c = c3120d.f29894c;
        this.f29895d = c3120d.f29895d;
        this.f29896e = c3120d.f29896e;
        this.f29897f = c3120d.f29897f;
        this.f29898g = c3120d.f29898g;
        this.f29899h = c3120d.f29899h;
        this.f29900i = c3120d.f29900i;
        this.f29901j = c3120d.f29901j;
        this.f29902k = c3120d.f29902k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f29892a, false);
        p305x4.b.u(parcel, 3, this.f29893b, false);
        p305x4.b.s(parcel, 4, this.f29894c, i10, false);
        p305x4.b.q(parcel, 5, this.f29895d);
        p305x4.b.c(parcel, 6, this.f29896e);
        p305x4.b.u(parcel, 7, this.f29897f, false);
        p305x4.b.s(parcel, 8, this.f29898g, i10, false);
        p305x4.b.q(parcel, 9, this.f29899h);
        p305x4.b.s(parcel, 10, this.f29900i, i10, false);
        p305x4.b.q(parcel, 11, this.f29901j);
        p305x4.b.s(parcel, 12, this.f29902k, i10, false);
        p305x4.b.b(parcel, iA);
    }

    C3120d(String str, String str2, p4 p4Var, long j10, boolean z10, String str3, C3212v c3212v, long j11, C3212v c3212v2, long j12, C3212v c3212v3) {
        this.f29892a = str;
        this.f29893b = str2;
        this.f29894c = p4Var;
        this.f29895d = j10;
        this.f29896e = z10;
        this.f29897f = str3;
        this.f29898g = c3212v;
        this.f29899h = j11;
        this.f29900i = c3212v2;
        this.f29901j = j12;
        this.f29902k = c3212v3;
    }
}
