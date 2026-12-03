package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C extends p074y4.a {
    public static final Parcelable.Creator<C> CREATOR = new D();
    private final O a;
    private final Q b;
    private final boolean c = true;
    private final boolean d;

    public C(O o, Q q, boolean z, boolean z2) {
        this.a = o;
        this.b = q;
        this.d = z2;
    }

    public final boolean X() {
        return this.d;
    }

    public final O h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, this.a, i, false);
        p074y4.b.s(parcel, 2, this.b, i, false);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.c(parcel, 4, this.d);
        p074y4.b.b(parcel, iA);
    }
}
