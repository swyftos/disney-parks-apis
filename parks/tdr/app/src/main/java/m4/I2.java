package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I2 extends p074y4.a {
    public static final Parcelable.Creator<I2> CREATOR = new C0426r9();
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;

    public I2() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 2, this.a);
        p074y4.b.n(parcel, 3, this.b);
        p074y4.b.n(parcel, 4, this.c);
        p074y4.b.n(parcel, 5, this.d);
        p074y4.b.n(parcel, 6, this.e);
        p074y4.b.n(parcel, 7, this.f);
        p074y4.b.c(parcel, 8, this.g);
        p074y4.b.u(parcel, 9, this.h, false);
        p074y4.b.b(parcel, iA);
    }

    public I2(int i, int i2, int i3, int i4, int i9, int i10, boolean z, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i9;
        this.f = i10;
        this.g = z;
        this.h = str;
    }
}
