package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A extends p074y4.a {
    public static final Parcelable.Creator<A> CREATOR = new B();
    private final int a;
    private final boolean b;

    public A(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean X() {
        return this.b;
    }

    public final int h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.c(parcel, 2, this.b);
        p074y4.b.b(parcel, iA);
    }
}
