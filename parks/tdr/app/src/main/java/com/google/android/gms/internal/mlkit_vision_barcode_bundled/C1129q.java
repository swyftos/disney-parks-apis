package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1129q extends p074y4.a {
    public static final Parcelable.Creator<C1129q> CREATOR = new J();
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;

    public C1129q(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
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
        p074y4.b.u(parcel, 6, this.f, false);
        p074y4.b.u(parcel, 7, this.g, false);
        p074y4.b.u(parcel, 8, this.h, false);
        p074y4.b.u(parcel, 9, this.i, false);
        p074y4.b.u(parcel, 10, this.j, false);
        p074y4.b.u(parcel, 11, this.k, false);
        p074y4.b.u(parcel, 12, this.l, false);
        p074y4.b.u(parcel, 13, this.m, false);
        p074y4.b.u(parcel, 14, this.n, false);
        p074y4.b.b(parcel, iA);
    }
}
