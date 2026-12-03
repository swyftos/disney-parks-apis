package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.J;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d extends p074y4.a {
    public static final Parcelable.Creator<d> CREATOR = new e();
    final int a;
    private final com.google.android.gms.common.b b;
    private final J c;

    d(int i, com.google.android.gms.common.b bVar, J j) {
        this.a = i;
        this.b = bVar;
        this.c = j;
    }

    public final J X() {
        return this.c;
    }

    public final com.google.android.gms.common.b h() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.s(parcel, 2, this.b, i, false);
        p074y4.b.s(parcel, 3, this.c, i, false);
        p074y4.b.b(parcel, iA);
    }
}
