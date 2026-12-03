package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O extends p074y4.a {
    public static final Parcelable.Creator<O> CREATOR = new P();
    private final float[] a;
    private final int b;
    private final boolean c;

    public O(float[] fArr, int i, boolean z) {
        this.a = fArr;
        this.b = i;
        this.c = z;
    }

    public final boolean X() {
        return this.c;
    }

    public final float[] Y() {
        return this.a;
    }

    public final int h() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.k(parcel, 1, fArr, false);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.b(parcel, iA);
    }
}
