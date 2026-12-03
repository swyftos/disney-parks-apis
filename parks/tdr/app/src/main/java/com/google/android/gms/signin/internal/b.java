package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.H;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b extends p074y4.a {
    public static final Parcelable.Creator<b> CREATOR = new c();
    final int a;
    final H b;

    b(int i, H h) {
        this.a = i;
        this.b = h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.s(parcel, 2, this.b, i, false);
        p074y4.b.b(parcel, iA);
    }
}
