package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1135aa extends p305x4.a {
    public static final Parcelable.Creator<C1135aa> CREATOR = new qa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f6207h;

    public C1135aa(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f6200a = i10;
        this.f6201b = i11;
        this.f6202c = i12;
        this.f6203d = i13;
        this.f6204e = i14;
        this.f6205f = i15;
        this.f6206g = z10;
        this.f6207h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f6200a);
        p305x4.b.n(parcel, 2, this.f6201b);
        p305x4.b.n(parcel, 3, this.f6202c);
        p305x4.b.n(parcel, 4, this.f6203d);
        p305x4.b.n(parcel, 5, this.f6204e);
        p305x4.b.n(parcel, 6, this.f6205f);
        p305x4.b.c(parcel, 7, this.f6206g);
        p305x4.b.u(parcel, 8, this.f6207h, false);
        p305x4.b.b(parcel, iA);
    }
}
