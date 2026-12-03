package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1153v extends p074y4.a {
    public static final Parcelable.Creator<C1153v> CREATOR = new V();
    private final String a;
    private final String b;

    public C1153v(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, str, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.b(parcel, iA);
    }
}
