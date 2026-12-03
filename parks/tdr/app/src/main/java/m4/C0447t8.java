package M4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0447t8 extends p074y4.a {
    public static final Parcelable.Creator<C0447t8> CREATOR = new Q8();
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public M4 f;
    public C0402p6 g;
    public Q6 h;
    public S7 i;
    public C0424r7 j;
    public C0379n5 k;
    public C0333j3 l;
    public K3 m;
    public C0356l4 n;
    public byte[] o;
    public boolean p;
    public double q;

    public C0447t8() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 2, this.a);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.n(parcel, 5, this.d);
        p074y4.b.x(parcel, 6, this.e, i, false);
        p074y4.b.s(parcel, 7, this.f, i, false);
        p074y4.b.s(parcel, 8, this.g, i, false);
        p074y4.b.s(parcel, 9, this.h, i, false);
        p074y4.b.s(parcel, 10, this.i, i, false);
        p074y4.b.s(parcel, 11, this.j, i, false);
        p074y4.b.s(parcel, 12, this.k, i, false);
        p074y4.b.s(parcel, 13, this.l, i, false);
        p074y4.b.s(parcel, 14, this.m, i, false);
        p074y4.b.s(parcel, 15, this.n, i, false);
        p074y4.b.g(parcel, 16, this.o, false);
        p074y4.b.c(parcel, 17, this.p);
        p074y4.b.h(parcel, 18, this.q);
        p074y4.b.b(parcel, iA);
    }

    public C0447t8(int i, String str, String str2, int i2, Point[] pointArr, M4 m4, C0402p6 c0402p6, Q6 q9, S7 s9, C0424r7 c0424r7, C0379n5 c0379n5, C0333j3 c0333j3, K3 k3, C0356l4 c0356l4, byte[] bArr, boolean z, double d) {
        this.a = i;
        this.b = str;
        this.o = bArr;
        this.c = str2;
        this.d = i2;
        this.e = pointArr;
        this.p = z;
        this.q = d;
        this.f = m4;
        this.g = c0402p6;
        this.h = q9;
        this.i = s9;
        this.j = c0424r7;
        this.k = c0379n5;
        this.l = c0333j3;
        this.m = k3;
        this.n = c0356l4;
    }
}
