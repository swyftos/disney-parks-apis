package L4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ma extends p305x4.a {
    public static final Parcelable.Creator<ma> CREATOR = new na();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f6400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Point[] f6401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ea f6403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ha f6404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ia f6405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final la f6406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ja f6407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final fa f6408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C1147ba f6409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C1159ca f6410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C1171da f6411o;

    public ma(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, ea eaVar, ha haVar, ia iaVar, la laVar, ja jaVar, fa faVar, C1147ba c1147ba, C1159ca c1159ca, C1171da c1171da) {
        this.f6397a = i10;
        this.f6398b = str;
        this.f6399c = str2;
        this.f6400d = bArr;
        this.f6401e = pointArr;
        this.f6402f = i11;
        this.f6403g = eaVar;
        this.f6404h = haVar;
        this.f6405i = iaVar;
        this.f6406j = laVar;
        this.f6407k = jaVar;
        this.f6408l = faVar;
        this.f6409m = c1147ba;
        this.f6410n = c1159ca;
        this.f6411o = c1171da;
    }

    public final int X() {
        return this.f6402f;
    }

    public final String Y() {
        return this.f6399c;
    }

    public final Point[] Z() {
        return this.f6401e;
    }

    public final int h() {
        return this.f6397a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f6397a);
        p305x4.b.u(parcel, 2, this.f6398b, false);
        p305x4.b.u(parcel, 3, this.f6399c, false);
        p305x4.b.g(parcel, 4, this.f6400d, false);
        p305x4.b.x(parcel, 5, this.f6401e, i10, false);
        p305x4.b.n(parcel, 6, this.f6402f);
        p305x4.b.s(parcel, 7, this.f6403g, i10, false);
        p305x4.b.s(parcel, 8, this.f6404h, i10, false);
        p305x4.b.s(parcel, 9, this.f6405i, i10, false);
        p305x4.b.s(parcel, 10, this.f6406j, i10, false);
        p305x4.b.s(parcel, 11, this.f6407k, i10, false);
        p305x4.b.s(parcel, 12, this.f6408l, i10, false);
        p305x4.b.s(parcel, 13, this.f6409m, i10, false);
        p305x4.b.s(parcel, 14, this.f6410n, i10, false);
        p305x4.b.s(parcel, 15, this.f6411o, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
