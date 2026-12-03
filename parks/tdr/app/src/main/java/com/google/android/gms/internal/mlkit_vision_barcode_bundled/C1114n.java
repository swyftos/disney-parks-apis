package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1114n extends p074y4.a {
    public static final Parcelable.Creator<C1114n> CREATOR = new G();
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final boolean g;
    private final String h;

    public C1114n(int i, int i2, int i3, int i4, int i9, int i10, boolean z, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i9;
        this.f = i10;
        this.g = z;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.n(parcel, 4, this.d);
        p074y4.b.n(parcel, 5, this.e);
        p074y4.b.n(parcel, 6, this.f);
        p074y4.b.c(parcel, 7, this.g);
        p074y4.b.u(parcel, 8, this.h, false);
        p074y4.b.b(parcel, iA);
    }
}
