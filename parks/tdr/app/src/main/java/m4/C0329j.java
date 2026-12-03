package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0329j extends p074y4.a {
    public static final Parcelable.Creator<C0329j> CREATOR = new C0340k();
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public C0329j(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 2, this.a);
        p074y4.b.n(parcel, 3, this.b);
        p074y4.b.n(parcel, 4, this.c);
        p074y4.b.q(parcel, 5, this.d);
        p074y4.b.n(parcel, 6, this.e);
        p074y4.b.b(parcel, iA);
    }
}
