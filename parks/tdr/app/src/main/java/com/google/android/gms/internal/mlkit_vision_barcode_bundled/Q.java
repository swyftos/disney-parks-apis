package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q extends p074y4.a {
    public static final Parcelable.Creator<Q> CREATOR = new S();
    private final float[] a;

    public Q(float[] fArr) {
        this.a = fArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.k(parcel, 1, fArr, false);
        p074y4.b.b(parcel, iA);
    }
}
