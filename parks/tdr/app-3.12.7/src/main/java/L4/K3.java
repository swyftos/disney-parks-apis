package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K3 extends p305x4.a {
    public static final Parcelable.Creator<K3> CREATOR = new ka();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O5 f5627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1300p6[] f5630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public M4[] f5631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f5632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1208h2[] f5633g;

    public K3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, this.f5627a, i10, false);
        p305x4.b.u(parcel, 3, this.f5628b, false);
        p305x4.b.u(parcel, 4, this.f5629c, false);
        p305x4.b.x(parcel, 5, this.f5630d, i10, false);
        p305x4.b.x(parcel, 6, this.f5631e, i10, false);
        p305x4.b.v(parcel, 7, this.f5632f, false);
        p305x4.b.x(parcel, 8, this.f5633g, i10, false);
        p305x4.b.b(parcel, iA);
    }

    public K3(O5 o10, String str, String str2, C1300p6[] c1300p6Arr, M4[] m4Arr, String[] strArr, C1208h2[] c1208h2Arr) {
        this.f5627a = o10;
        this.f5628b = str;
        this.f5629c = str2;
        this.f5630d = c1300p6Arr;
        this.f5631e = m4Arr;
        this.f5632f = strArr;
        this.f5633g = c1208h2Arr;
    }
}
