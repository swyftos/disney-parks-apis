package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z extends p074y4.a {
    public static final Parcelable.Creator<Z> CREATOR = new C1050a0();
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final long e;

    public Z(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    public final int X() {
        return this.a;
    }

    public final int Y() {
        return this.d;
    }

    public final int Z() {
        return this.b;
    }

    public final int h() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.n(parcel, 4, this.d);
        p074y4.b.q(parcel, 5, this.e);
        p074y4.b.b(parcel, iA);
    }
}
