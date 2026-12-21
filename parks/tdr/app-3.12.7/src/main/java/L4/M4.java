package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M4 extends p305x4.a {
    public static final Parcelable.Creator<M4> CREATOR = new C1124a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5660d;

    public M4() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f5657a);
        p305x4.b.u(parcel, 3, this.f5658b, false);
        p305x4.b.u(parcel, 4, this.f5659c, false);
        p305x4.b.u(parcel, 5, this.f5660d, false);
        p305x4.b.b(parcel, iA);
    }

    public M4(int i10, String str, String str2, String str3) {
        this.f5657a = i10;
        this.f5658b = str;
        this.f5659c = str2;
        this.f5660d = str3;
    }
}
