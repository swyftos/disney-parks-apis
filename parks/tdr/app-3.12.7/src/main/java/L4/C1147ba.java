package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1147ba extends p305x4.a {
    public static final Parcelable.Creator<C1147ba> CREATOR = new ra();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1135aa f6221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C1135aa f6222g;

    public C1147ba(String str, String str2, String str3, String str4, String str5, C1135aa c1135aa, C1135aa c1135aa2) {
        this.f6216a = str;
        this.f6217b = str2;
        this.f6218c = str3;
        this.f6219d = str4;
        this.f6220e = str5;
        this.f6221f = c1135aa;
        this.f6222g = c1135aa2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f6216a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f6217b, false);
        p305x4.b.u(parcel, 3, this.f6218c, false);
        p305x4.b.u(parcel, 4, this.f6219d, false);
        p305x4.b.u(parcel, 5, this.f6220e, false);
        p305x4.b.s(parcel, 6, this.f6221f, i10, false);
        p305x4.b.s(parcel, 7, this.f6222g, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
