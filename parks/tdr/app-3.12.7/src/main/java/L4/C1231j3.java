package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1231j3 extends p305x4.a {
    public static final Parcelable.Creator<C1231j3> CREATOR = new S9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I2 f6353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I2 f6354g;

    public C1231j3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f6348a, false);
        p305x4.b.u(parcel, 3, this.f6349b, false);
        p305x4.b.u(parcel, 4, this.f6350c, false);
        p305x4.b.u(parcel, 5, this.f6351d, false);
        p305x4.b.u(parcel, 6, this.f6352e, false);
        p305x4.b.s(parcel, 7, this.f6353f, i10, false);
        p305x4.b.s(parcel, 8, this.f6354g, i10, false);
        p305x4.b.b(parcel, iA);
    }

    public C1231j3(String str, String str2, String str3, String str4, String str5, I2 i10, I2 i11) {
        this.f6348a = str;
        this.f6349b = str2;
        this.f6350c = str3;
        this.f6351d = str4;
        this.f6352e = str5;
        this.f6353f = i10;
        this.f6354g = i11;
    }
}
