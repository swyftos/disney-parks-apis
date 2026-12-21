package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class oa extends p305x4.a {
    public static final Parcelable.Creator<oa> CREATOR = new pa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6443b;

    public oa(int i10, boolean z10) {
        this.f6442a = i10;
        this.f6443b = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f6442a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.c(parcel, 2, this.f6443b);
        p305x4.b.b(parcel, iA);
    }
}
