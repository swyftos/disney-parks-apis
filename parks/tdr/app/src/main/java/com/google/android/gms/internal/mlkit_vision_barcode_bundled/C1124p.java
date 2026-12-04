package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1124p extends p074y4.a {
    public static final Parcelable.Creator<C1124p> CREATOR = new I();
    private final C1143t a;
    private final String b;
    private final String c;
    private final C1148u[] d;
    private final r[] e;
    private final String[] f;
    private final C1109m[] g;

    public C1124p(C1143t c1143t, String str, String str2, C1148u[] c1148uArr, r[] rVarArr, String[] strArr, C1109m[] c1109mArr) {
        this.a = c1143t;
        this.b = str;
        this.c = str2;
        this.d = c1148uArr;
        this.e = rVarArr;
        this.f = strArr;
        this.g = c1109mArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C1143t c1143t = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, c1143t, i, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.x(parcel, 4, this.d, i, false);
        p074y4.b.x(parcel, 5, this.e, i, false);
        p074y4.b.v(parcel, 6, this.f, false);
        p074y4.b.x(parcel, 7, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }
}
