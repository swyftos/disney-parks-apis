package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1119o extends p074y4.a {
    public static final Parcelable.Creator<C1119o> CREATOR = new H();
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final C1114n f;
    private final C1114n g;

    public C1119o(String str, String str2, String str3, String str4, String str5, C1114n c1114n, C1114n c1114n2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = c1114n;
        this.g = c1114n2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, str, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.u(parcel, 4, this.d, false);
        p074y4.b.u(parcel, 5, this.e, false);
        p074y4.b.s(parcel, 6, this.f, i, false);
        p074y4.b.s(parcel, 7, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }
}
