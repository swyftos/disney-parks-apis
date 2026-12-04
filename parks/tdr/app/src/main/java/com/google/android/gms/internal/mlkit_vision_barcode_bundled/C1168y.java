package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1168y extends p074y4.a {
    public static final Parcelable.Creator<C1168y> CREATOR = new C1173z();
    private final int a;
    private final String b;
    private final String c;
    private final byte[] d;
    private final Point[] e;
    private final int f;
    private final r g;
    private final C1148u h;
    private final C1153v i;
    private final C1163x j;
    private final C1158w k;
    private final C1138s l;
    private final C1119o m;
    private final C1124p n;
    private final C1129q o;

    public C1168y(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, r rVar, C1148u c1148u, C1153v c1153v, C1163x c1163x, C1158w c1158w, C1138s c1138s, C1119o c1119o, C1124p c1124p, C1129q c1129q) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = rVar;
        this.h = c1148u;
        this.i = c1153v;
        this.j = c1163x;
        this.k = c1158w;
        this.l = c1138s;
        this.m = c1119o;
        this.n = c1124p;
        this.o = c1129q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.g(parcel, 4, this.d, false);
        p074y4.b.x(parcel, 5, this.e, i, false);
        p074y4.b.n(parcel, 6, this.f);
        p074y4.b.s(parcel, 7, this.g, i, false);
        p074y4.b.s(parcel, 8, this.h, i, false);
        p074y4.b.s(parcel, 9, this.i, i, false);
        p074y4.b.s(parcel, 10, this.j, i, false);
        p074y4.b.s(parcel, 11, this.k, i, false);
        p074y4.b.s(parcel, 12, this.l, i, false);
        p074y4.b.s(parcel, 13, this.m, i, false);
        p074y4.b.s(parcel, 14, this.n, i, false);
        p074y4.b.s(parcel, 15, this.o, i, false);
        p074y4.b.b(parcel, iA);
    }
}
