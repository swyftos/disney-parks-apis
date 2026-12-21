package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S7 extends p305x4.a {
    public static final Parcelable.Creator<S7> CREATOR = new C1194g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5800c;

    public S7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f5798a, false);
        p305x4.b.u(parcel, 3, this.f5799b, false);
        p305x4.b.n(parcel, 4, this.f5800c);
        p305x4.b.b(parcel, iA);
    }

    public S7(String str, String str2, int i10) {
        this.f5798a = str;
        this.f5799b = str2;
        this.f5800c = i10;
    }
}
