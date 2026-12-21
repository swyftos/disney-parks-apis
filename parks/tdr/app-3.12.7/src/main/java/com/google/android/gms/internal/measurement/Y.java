package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y extends p305x4.a {
    public static final Parcelable.Creator<Y> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f27327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27328h;

    public Y(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f27321a = j10;
        this.f27322b = j11;
        this.f27323c = z10;
        this.f27324d = str;
        this.f27325e = str2;
        this.f27326f = str3;
        this.f27327g = bundle;
        this.f27328h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.q(parcel, 1, this.f27321a);
        p305x4.b.q(parcel, 2, this.f27322b);
        p305x4.b.c(parcel, 3, this.f27323c);
        p305x4.b.u(parcel, 4, this.f27324d, false);
        p305x4.b.u(parcel, 5, this.f27325e, false);
        p305x4.b.u(parcel, 6, this.f27326f, false);
        p305x4.b.e(parcel, 7, this.f27327g, false);
        p305x4.b.u(parcel, 8, this.f27328h, false);
        p305x4.b.b(parcel, iA);
    }
}
