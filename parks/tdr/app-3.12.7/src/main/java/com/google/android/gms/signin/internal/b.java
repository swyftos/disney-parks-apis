package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.H;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b extends p305x4.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f30436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final H f30437b;

    b(int i10, H h10) {
        this.f30436a = i10;
        this.f30437b = h10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f30436a);
        p305x4.b.s(parcel, 2, this.f30437b, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
