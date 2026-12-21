package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class h extends p305x4.a {
    public static final Parcelable.Creator<h> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f29422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29424c;

    public h(LatLng latLng, String str, String str2) {
        this.f29422a = latLng;
        this.f29423b = str;
        this.f29424c = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, this.f29422a, i10, false);
        p305x4.b.u(parcel, 3, this.f29423b, false);
        p305x4.b.u(parcel, 4, this.f29424c, false);
        p305x4.b.b(parcel, iA);
    }
}
