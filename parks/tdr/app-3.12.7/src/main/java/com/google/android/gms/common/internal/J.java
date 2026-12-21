package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J extends p305x4.a {
    public static final Parcelable.Creator<J> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final IBinder f26608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.b f26609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f26611e;

    J(int i10, IBinder iBinder, com.google.android.gms.common.b bVar, boolean z10, boolean z11) {
        this.f26607a = i10;
        this.f26608b = iBinder;
        this.f26609c = bVar;
        this.f26610d = z10;
        this.f26611e = z11;
    }

    public final IAccountAccessor X() {
        IBinder iBinder = this.f26608b;
        if (iBinder == null) {
            return null;
        }
        return IAccountAccessor.Stub.S(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return this.f26609c.equals(j10.f26609c) && C2607l.a(X(), j10.X());
    }

    public final com.google.android.gms.common.b h() {
        return this.f26609c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f26607a);
        p305x4.b.m(parcel, 2, this.f26608b, false);
        p305x4.b.s(parcel, 3, this.f26609c, i10, false);
        p305x4.b.c(parcel, 4, this.f26610d);
        p305x4.b.c(parcel, 5, this.f26611e);
        p305x4.b.b(parcel, iA);
    }
}
