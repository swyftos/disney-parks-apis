package M4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ma extends p074y4.a {
    public static final Parcelable.Creator<ma> CREATOR = new na();
    private final int a;
    private final String b;
    private final String c;
    private final byte[] d;
    private final Point[] e;
    private final int f;
    private final ea g;
    private final ha h;
    private final ia i;
    private final la j;
    private final ja k;
    private final fa l;
    private final C0249ba m;
    private final C0261ca n;
    private final C0273da o;

    public ma(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, ea eaVar, ha haVar, ia iaVar, la laVar, ja jaVar, fa faVar, C0249ba c0249ba, C0261ca c0261ca, C0273da c0273da) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = eaVar;
        this.h = haVar;
        this.i = iaVar;
        this.j = laVar;
        this.k = jaVar;
        this.l = faVar;
        this.m = c0249ba;
        this.n = c0261ca;
        this.o = c0273da;
    }

    public final int X() {
        return this.f;
    }

    public final String Y() {
        return this.c;
    }

    public final Point[] Z() {
        return this.e;
    }

    public final int h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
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
