package L4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1345t8 extends p305x4.a {
    public static final Parcelable.Creator<C1345t8> CREATOR = new Q8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Point[] f6510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public M4 f6511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1300p6 f6512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q6 f6513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S7 f6514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1322r7 f6515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1277n5 f6516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1231j3 f6517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public K3 f6518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1254l4 f6519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f6520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f6522q;

    public C1345t8() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f6506a);
        p305x4.b.u(parcel, 3, this.f6507b, false);
        p305x4.b.u(parcel, 4, this.f6508c, false);
        p305x4.b.n(parcel, 5, this.f6509d);
        p305x4.b.x(parcel, 6, this.f6510e, i10, false);
        p305x4.b.s(parcel, 7, this.f6511f, i10, false);
        p305x4.b.s(parcel, 8, this.f6512g, i10, false);
        p305x4.b.s(parcel, 9, this.f6513h, i10, false);
        p305x4.b.s(parcel, 10, this.f6514i, i10, false);
        p305x4.b.s(parcel, 11, this.f6515j, i10, false);
        p305x4.b.s(parcel, 12, this.f6516k, i10, false);
        p305x4.b.s(parcel, 13, this.f6517l, i10, false);
        p305x4.b.s(parcel, 14, this.f6518m, i10, false);
        p305x4.b.s(parcel, 15, this.f6519n, i10, false);
        p305x4.b.g(parcel, 16, this.f6520o, false);
        p305x4.b.c(parcel, 17, this.f6521p);
        p305x4.b.h(parcel, 18, this.f6522q);
        p305x4.b.b(parcel, iA);
    }

    public C1345t8(int i10, String str, String str2, int i11, Point[] pointArr, M4 m10, C1300p6 c1300p6, Q6 q10, S7 s10, C1322r7 c1322r7, C1277n5 c1277n5, C1231j3 c1231j3, K3 k10, C1254l4 c1254l4, byte[] bArr, boolean z10, double d10) {
        this.f6506a = i10;
        this.f6507b = str;
        this.f6520o = bArr;
        this.f6508c = str2;
        this.f6509d = i11;
        this.f6510e = pointArr;
        this.f6521p = z10;
        this.f6522q = d10;
        this.f6511f = m10;
        this.f6512g = c1300p6;
        this.f6513h = q10;
        this.f6514i = s10;
        this.f6515j = c1322r7;
        this.f6516k = c1277n5;
        this.f6517l = c1231j3;
        this.f6518m = k10;
        this.f6519n = c1254l4;
    }
}
