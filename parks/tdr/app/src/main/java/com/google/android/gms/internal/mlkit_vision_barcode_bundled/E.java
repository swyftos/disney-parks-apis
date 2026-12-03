package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E extends p074y4.a {
    public static final Parcelable.Creator<E> CREATOR = new F();
    private final M a;

    public E(M m) {
        this.a = m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        M m = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, m, i, false);
        p074y4.b.b(parcel, iA);
    }
}
