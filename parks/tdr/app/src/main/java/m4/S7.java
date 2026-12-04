package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S7 extends p074y4.a {
    public static final Parcelable.Creator<S7> CREATOR = new C0296g();
    public String a;
    public String b;
    public int c;

    public S7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.n(parcel, 4, this.c);
        p074y4.b.b(parcel, iA);
    }

    public S7(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }
}
