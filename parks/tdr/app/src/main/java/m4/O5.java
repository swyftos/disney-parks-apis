package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O5 extends p074y4.a {
    public static final Parcelable.Creator<O5> CREATOR = new C0250c();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public O5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.u(parcel, 5, this.d, false);
        p074y4.b.u(parcel, 6, this.e, false);
        p074y4.b.u(parcel, 7, this.f, false);
        p074y4.b.u(parcel, 8, this.g, false);
        p074y4.b.b(parcel, iA);
    }

    public O5(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }
}
