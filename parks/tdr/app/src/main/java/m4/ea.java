package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ea extends p074y4.a {
    public static final Parcelable.Creator<ea> CREATOR = new ua();
    private final int a;
    private final String b;
    private final String c;
    private final String d;

    public ea(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.u(parcel, 4, this.d, false);
        p074y4.b.b(parcel, iA);
    }
}
