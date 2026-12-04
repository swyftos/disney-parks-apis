package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M extends p074y4.a {
    public static final Parcelable.Creator<M> CREATOR = new N();
    private final boolean a;
    private final byte[] b;
    private final boolean c;
    private final float d;
    private final boolean e;

    public M(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.a = z;
        this.b = bArr;
        this.c = z2;
        this.d = f;
        this.e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.c(parcel, 1, z);
        p074y4.b.g(parcel, 2, this.b, false);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.j(parcel, 4, this.d);
        p074y4.b.c(parcel, 5, this.e);
        p074y4.b.b(parcel, iA);
    }
}
