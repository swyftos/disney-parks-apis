package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1322r7 extends p305x4.a {
    public static final Parcelable.Creator<C1322r7> CREATOR = new C1183f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6472b;

    public C1322r7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f6471a, false);
        p305x4.b.u(parcel, 3, this.f6472b, false);
        p305x4.b.b(parcel, iA);
    }

    public C1322r7(String str, String str2) {
        this.f6471a = str;
        this.f6472b = str2;
    }
}
