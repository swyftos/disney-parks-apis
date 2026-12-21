package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1208h2 extends p305x4.a {
    public static final Parcelable.Creator<C1208h2> CREATOR = new G1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f6325b;

    public C1208h2() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f6324a);
        p305x4.b.v(parcel, 3, this.f6325b, false);
        p305x4.b.b(parcel, iA);
    }

    public C1208h2(int i10, String[] strArr) {
        this.f6324a = i10;
        this.f6325b = strArr;
    }
}
