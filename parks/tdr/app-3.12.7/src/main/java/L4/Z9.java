package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z9 extends p305x4.a {
    public static final Parcelable.Creator<Z9> CREATOR = new Y9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f6195b;

    public Z9(int i10, String[] strArr) {
        this.f6194a = i10;
        this.f6195b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f6194a);
        p305x4.b.v(parcel, 2, this.f6195b, false);
        p305x4.b.b(parcel, iA);
    }
}
