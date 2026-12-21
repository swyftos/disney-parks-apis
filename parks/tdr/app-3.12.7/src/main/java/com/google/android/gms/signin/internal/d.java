package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.J;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d extends p305x4.a {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f30438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.b f30439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f30440c;

    d(int i10, com.google.android.gms.common.b bVar, J j10) {
        this.f30438a = i10;
        this.f30439b = bVar;
        this.f30440c = j10;
    }

    public final J X() {
        return this.f30440c;
    }

    public final com.google.android.gms.common.b h() {
        return this.f30439b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f30438a);
        p305x4.b.s(parcel, 2, this.f30439b, i10, false);
        p305x4.b.s(parcel, 3, this.f30440c, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
