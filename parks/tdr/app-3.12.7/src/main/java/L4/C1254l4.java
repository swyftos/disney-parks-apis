package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1254l4 extends p305x4.a {
    public static final Parcelable.Creator<C1254l4> CREATOR = new Da();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f6380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f6383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f6386n;

    public C1254l4() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f6373a, false);
        p305x4.b.u(parcel, 3, this.f6374b, false);
        p305x4.b.u(parcel, 4, this.f6375c, false);
        p305x4.b.u(parcel, 5, this.f6376d, false);
        p305x4.b.u(parcel, 6, this.f6377e, false);
        p305x4.b.u(parcel, 7, this.f6378f, false);
        p305x4.b.u(parcel, 8, this.f6379g, false);
        p305x4.b.u(parcel, 9, this.f6380h, false);
        p305x4.b.u(parcel, 10, this.f6381i, false);
        p305x4.b.u(parcel, 11, this.f6382j, false);
        p305x4.b.u(parcel, 12, this.f6383k, false);
        p305x4.b.u(parcel, 13, this.f6384l, false);
        p305x4.b.u(parcel, 14, this.f6385m, false);
        p305x4.b.u(parcel, 15, this.f6386n, false);
        p305x4.b.b(parcel, iA);
    }

    public C1254l4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f6373a = str;
        this.f6374b = str2;
        this.f6375c = str3;
        this.f6376d = str4;
        this.f6377e = str5;
        this.f6378f = str6;
        this.f6379g = str7;
        this.f6380h = str8;
        this.f6381i = str9;
        this.f6382j = str10;
        this.f6383k = str11;
        this.f6384l = str12;
        this.f6385m = str13;
        this.f6386n = str14;
    }
}
