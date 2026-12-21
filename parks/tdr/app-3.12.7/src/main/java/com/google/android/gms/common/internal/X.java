package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X extends p305x4.a {
    public static final Parcelable.Creator<X> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f26629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.gms.common.d[] f26630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f26631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C2600e f26632d;

    X(Bundle bundle, com.google.android.gms.common.d[] dVarArr, int i10, C2600e c2600e) {
        this.f26629a = bundle;
        this.f26630b = dVarArr;
        this.f26631c = i10;
        this.f26632d = c2600e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.e(parcel, 1, this.f26629a, false);
        p305x4.b.x(parcel, 2, this.f26630b, i10, false);
        p305x4.b.n(parcel, 3, this.f26631c);
        p305x4.b.s(parcel, 4, this.f26632d, i10, false);
        p305x4.b.b(parcel, iA);
    }

    public X() {
    }
}
