package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J extends p074y4.a {
    public static final Parcelable.Creator<J> CREATOR = new K();
    final int a;
    final IBinder b;
    private final com.google.android.gms.common.b c;
    private final boolean d;
    private final boolean e;

    J(int i, IBinder iBinder, com.google.android.gms.common.b bVar, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = bVar;
        this.d = z;
        this.e = z2;
    }

    public final IAccountAccessor X() {
        IBinder iBinder = this.b;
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
        J j = (J) obj;
        return this.c.equals(j.c) && C0818l.a(X(), j.X());
    }

    public final com.google.android.gms.common.b h() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.m(parcel, 2, this.b, false);
        p074y4.b.s(parcel, 3, this.c, i, false);
        p074y4.b.c(parcel, 4, this.d);
        p074y4.b.c(parcel, 5, this.e);
        p074y4.b.b(parcel, iA);
    }
}
