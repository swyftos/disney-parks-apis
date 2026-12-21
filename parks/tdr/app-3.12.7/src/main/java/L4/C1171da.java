package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.da, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1171da extends p305x4.a {
    public static final Parcelable.Creator<C1171da> CREATOR = new ta();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f6250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f6251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f6252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f6253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f6254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f6255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f6256n;

    public C1171da(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f6243a = str;
        this.f6244b = str2;
        this.f6245c = str3;
        this.f6246d = str4;
        this.f6247e = str5;
        this.f6248f = str6;
        this.f6249g = str7;
        this.f6250h = str8;
        this.f6251i = str9;
        this.f6252j = str10;
        this.f6253k = str11;
        this.f6254l = str12;
        this.f6255m = str13;
        this.f6256n = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f6243a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f6244b, false);
        p305x4.b.u(parcel, 3, this.f6245c, false);
        p305x4.b.u(parcel, 4, this.f6246d, false);
        p305x4.b.u(parcel, 5, this.f6247e, false);
        p305x4.b.u(parcel, 6, this.f6248f, false);
        p305x4.b.u(parcel, 7, this.f6249g, false);
        p305x4.b.u(parcel, 8, this.f6250h, false);
        p305x4.b.u(parcel, 9, this.f6251i, false);
        p305x4.b.u(parcel, 10, this.f6252j, false);
        p305x4.b.u(parcel, 11, this.f6253k, false);
        p305x4.b.u(parcel, 12, this.f6254l, false);
        p305x4.b.u(parcel, 13, this.f6255m, false);
        p305x4.b.u(parcel, 14, this.f6256n, false);
        p305x4.b.b(parcel, iA);
    }
}
