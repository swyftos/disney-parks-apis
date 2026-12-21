package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I2 extends p305x4.a {
    public static final Parcelable.Creator<I2> CREATOR = new C1324r9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5598h;

    public I2() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f5591a);
        p305x4.b.n(parcel, 3, this.f5592b);
        p305x4.b.n(parcel, 4, this.f5593c);
        p305x4.b.n(parcel, 5, this.f5594d);
        p305x4.b.n(parcel, 6, this.f5595e);
        p305x4.b.n(parcel, 7, this.f5596f);
        p305x4.b.c(parcel, 8, this.f5597g);
        p305x4.b.u(parcel, 9, this.f5598h, false);
        p305x4.b.b(parcel, iA);
    }

    public I2(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f5591a = i10;
        this.f5592b = i11;
        this.f5593c = i12;
        this.f5594d = i13;
        this.f5595e = i14;
        this.f5596f = i15;
        this.f5597g = z10;
        this.f5598h = str;
    }
}
