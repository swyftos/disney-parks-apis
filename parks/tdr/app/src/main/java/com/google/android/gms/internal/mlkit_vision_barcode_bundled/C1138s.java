package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1138s extends p074y4.a {
    public static final Parcelable.Creator<C1138s> CREATOR = new L();
    private final double a;
    private final double b;

    public C1138s(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        double d = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.h(parcel, 1, d);
        p074y4.b.h(parcel, 2, this.b);
        p074y4.b.b(parcel, iA);
    }
}
