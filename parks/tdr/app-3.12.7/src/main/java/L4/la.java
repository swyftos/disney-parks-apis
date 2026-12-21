package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class la extends p305x4.a {
    public static final Parcelable.Creator<la> CREATOR = new Aa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6391c;

    public la(String str, String str2, int i10) {
        this.f6389a = str;
        this.f6390b = str2;
        this.f6391c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f6389a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f6390b, false);
        p305x4.b.n(parcel, 3, this.f6391c);
        p305x4.b.b(parcel, iA);
    }
}
