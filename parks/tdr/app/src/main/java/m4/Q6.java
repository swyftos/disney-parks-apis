package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q6 extends p074y4.a {
    public static final Parcelable.Creator<Q6> CREATOR = new C0274e();
    public String a;
    public String b;

    public Q6() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.b(parcel, iA);
    }

    public Q6(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
