package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0249ba extends p074y4.a {
    public static final Parcelable.Creator<C0249ba> CREATOR = new ra();
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final C0237aa f;
    private final C0237aa g;

    public C0249ba(String str, String str2, String str3, String str4, String str5, C0237aa c0237aa, C0237aa c0237aa2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = c0237aa;
        this.g = c0237aa2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, str, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.u(parcel, 4, this.d, false);
        p074y4.b.u(parcel, 5, this.e, false);
        p074y4.b.s(parcel, 6, this.f, i, false);
        p074y4.b.s(parcel, 7, this.g, i, false);
        p074y4.b.b(parcel, iA);
    }
}
