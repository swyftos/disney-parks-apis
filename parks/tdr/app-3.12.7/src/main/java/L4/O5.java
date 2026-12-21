package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O5 extends p305x4.a {
    public static final Parcelable.Creator<O5> CREATOR = new C1148c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5686g;

    public O5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f5680a, false);
        p305x4.b.u(parcel, 3, this.f5681b, false);
        p305x4.b.u(parcel, 4, this.f5682c, false);
        p305x4.b.u(parcel, 5, this.f5683d, false);
        p305x4.b.u(parcel, 6, this.f5684e, false);
        p305x4.b.u(parcel, 7, this.f5685f, false);
        p305x4.b.u(parcel, 8, this.f5686g, false);
        p305x4.b.b(parcel, iA);
    }

    public O5(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f5680a = str;
        this.f5681b = str2;
        this.f5682c = str3;
        this.f5683d = str4;
        this.f5684e = str5;
        this.f5685f = str6;
        this.f5686g = str7;
    }
}
