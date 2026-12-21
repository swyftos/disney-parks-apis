package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.ca, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1159ca extends p305x4.a {
    public static final Parcelable.Creator<C1159ca> CREATOR = new sa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ga f6230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ha[] f6233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ea[] f6234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f6235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Z9[] f6236g;

    public C1159ca(ga gaVar, String str, String str2, ha[] haVarArr, ea[] eaVarArr, String[] strArr, Z9[] z9Arr) {
        this.f6230a = gaVar;
        this.f6231b = str;
        this.f6232c = str2;
        this.f6233d = haVarArr;
        this.f6234e = eaVarArr;
        this.f6235f = strArr;
        this.f6236g = z9Arr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, this.f6230a, i10, false);
        p305x4.b.u(parcel, 2, this.f6231b, false);
        p305x4.b.u(parcel, 3, this.f6232c, false);
        p305x4.b.x(parcel, 4, this.f6233d, i10, false);
        p305x4.b.x(parcel, 5, this.f6234e, i10, false);
        p305x4.b.v(parcel, 6, this.f6235f, false);
        p305x4.b.x(parcel, 7, this.f6236g, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
