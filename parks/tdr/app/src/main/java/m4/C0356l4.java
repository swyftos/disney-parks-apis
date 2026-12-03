package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0356l4 extends p074y4.a {
    public static final Parcelable.Creator<C0356l4> CREATOR = new Da();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public C0356l4() {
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
        p074y4.b.u(parcel, 9, this.h, false);
        p074y4.b.u(parcel, 10, this.i, false);
        p074y4.b.u(parcel, 11, this.j, false);
        p074y4.b.u(parcel, 12, this.k, false);
        p074y4.b.u(parcel, 13, this.l, false);
        p074y4.b.u(parcel, 14, this.m, false);
        p074y4.b.u(parcel, 15, this.n, false);
        p074y4.b.b(parcel, iA);
    }

    public C0356l4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
    }
}
