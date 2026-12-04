package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.ca, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0261ca extends p074y4.a {
    public static final Parcelable.Creator<C0261ca> CREATOR = new sa();
    private final ga a;
    private final String b;
    private final String c;
    private final ha[] d;
    private final ea[] e;
    private final String[] f;
    private final Z9[] g;

    public C0261ca(ga gaVar, String str, String str2, ha[] haVarArr, ea[] eaVarArr, String[] strArr, Z9[] z9Arr) {
        this.a = gaVar;
        this.b = str;
        this.c = str2;
        this.d = haVarArr;
        this.e = eaVarArr;
        this.f = strArr;
        this.g = z9Arr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, this.a, i, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.x(parcel, 4, this.d, i, false);
        p074y4.b.x(parcel, 5, this.e, i, false);
        p074y4.b.v(parcel, 6, this.f, false);
        p074y4.b.x(parcel, 7, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }
}
