package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K3 extends p074y4.a {
    public static final Parcelable.Creator<K3> CREATOR = new ka();
    public O5 a;
    public String b;
    public String c;
    public C0402p6[] d;
    public M4[] e;
    public String[] f;
    public C0310h2[] g;

    public K3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 2, this.a, i, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.x(parcel, 5, this.d, i, false);
        p074y4.b.x(parcel, 6, this.e, i, false);
        p074y4.b.v(parcel, 7, this.f, false);
        p074y4.b.x(parcel, 8, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }

    public K3(O5 o9, String str, String str2, C0402p6[] c0402p6Arr, M4[] m4Arr, String[] strArr, C0310h2[] c0310h2Arr) {
        this.a = o9;
        this.b = str;
        this.c = str2;
        this.d = c0402p6Arr;
        this.e = m4Arr;
        this.f = strArr;
        this.g = c0310h2Arr;
    }
}
