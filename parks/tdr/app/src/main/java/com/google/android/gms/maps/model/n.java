package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class n extends p074y4.a {
    public static final Parcelable.Creator<n> CREATOR = new F();
    public final int a;
    public final int b;
    public final byte[] c;

    public n(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 2, this.a);
        p074y4.b.n(parcel, 3, this.b);
        p074y4.b.g(parcel, 4, this.c, false);
        p074y4.b.b(parcel, iA);
    }
}
