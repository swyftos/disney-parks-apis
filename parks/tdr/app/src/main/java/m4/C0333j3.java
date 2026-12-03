package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0333j3 extends p074y4.a {
    public static final Parcelable.Creator<C0333j3> CREATOR = new S9();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public I2 f;
    public I2 g;

    public C0333j3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.u(parcel, 5, this.d, false);
        p074y4.b.u(parcel, 6, this.e, false);
        p074y4.b.s(parcel, 7, this.f, i, false);
        p074y4.b.s(parcel, 8, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }

    public C0333j3(String str, String str2, String str3, String str4, String str5, I2 i2, I2 i3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i2;
        this.g = i3;
    }
}
