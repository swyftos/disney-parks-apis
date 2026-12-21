package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1300p6 extends p305x4.a {
    public static final Parcelable.Creator<C1300p6> CREATOR = new C1160d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6449b;

    public C1300p6() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f6448a);
        p305x4.b.u(parcel, 3, this.f6449b, false);
        p305x4.b.b(parcel, iA);
    }

    public C1300p6(int i10, String str) {
        this.f6448a = i10;
        this.f6449b = str;
    }
}
