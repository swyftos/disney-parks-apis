package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0379n5 extends p074y4.a {
    public static final Parcelable.Creator<C0379n5> CREATOR = new C0238b();
    public double a;
    public double b;

    public C0379n5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.h(parcel, 2, this.a);
        p074y4.b.h(parcel, 3, this.b);
        p074y4.b.b(parcel, iA);
    }

    public C0379n5(double d, double d2) {
        this.a = d;
        this.b = d2;
    }
}
