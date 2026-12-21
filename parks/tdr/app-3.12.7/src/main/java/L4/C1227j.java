package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: L4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1227j extends p305x4.a {
    public static final Parcelable.Creator<C1227j> CREATOR = new C1238k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6346e;

    public C1227j(int i10, int i11, int i12, long j10, int i13) {
        this.f6342a = i10;
        this.f6343b = i11;
        this.f6344c = i12;
        this.f6345d = j10;
        this.f6346e = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f6342a);
        p305x4.b.n(parcel, 3, this.f6343b);
        p305x4.b.n(parcel, 4, this.f6344c);
        p305x4.b.q(parcel, 5, this.f6345d);
        p305x4.b.n(parcel, 6, this.f6346e);
        p305x4.b.b(parcel, iA);
    }
}
