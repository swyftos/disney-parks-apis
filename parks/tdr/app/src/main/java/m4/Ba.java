package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Ba extends p074y4.a {
    public static final Parcelable.Creator<Ba> CREATOR = new Ca();
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final long e;

    public Ba(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.n(parcel, 4, this.d);
        p074y4.b.q(parcel, 5, this.e);
        p074y4.b.b(parcel, iA);
    }
}
