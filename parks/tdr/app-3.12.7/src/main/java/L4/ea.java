package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ea extends p305x4.a {
    public static final Parcelable.Creator<ea> CREATOR = new ua();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6280d;

    public ea(int i10, String str, String str2, String str3) {
        this.f6277a = i10;
        this.f6278b = str;
        this.f6279c = str2;
        this.f6280d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f6277a);
        p305x4.b.u(parcel, 2, this.f6278b, false);
        p305x4.b.u(parcel, 3, this.f6279c, false);
        p305x4.b.u(parcel, 4, this.f6280d, false);
        p305x4.b.b(parcel, iA);
    }
}
