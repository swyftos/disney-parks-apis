package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class fa extends p074y4.a {
    public static final Parcelable.Creator<fa> CREATOR = new va();
    private final double a;
    private final double b;

    public fa(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.h(parcel, 1, this.a);
        p074y4.b.h(parcel, 2, this.b);
        p074y4.b.b(parcel, iA);
    }
}
