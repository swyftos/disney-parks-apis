package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class fa extends p305x4.a {
    public static final Parcelable.Creator<fa> CREATOR = new va();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f6303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f6304b;

    public fa(double d10, double d11) {
        this.f6303a = d10;
        this.f6304b = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.h(parcel, 1, this.f6303a);
        p305x4.b.h(parcel, 2, this.f6304b);
        p305x4.b.b(parcel, iA);
    }
}
