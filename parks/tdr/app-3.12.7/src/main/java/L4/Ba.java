package L4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Ba extends p305x4.a {
    public static final Parcelable.Creator<Ba> CREATOR = new Ca();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f5395e;

    public Ba(int i10, int i11, int i12, int i13, long j10) {
        this.f5391a = i10;
        this.f5392b = i11;
        this.f5393c = i12;
        this.f5394d = i13;
        this.f5395e = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5391a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f5392b);
        p305x4.b.n(parcel, 3, this.f5393c);
        p305x4.b.n(parcel, 4, this.f5394d);
        p305x4.b.q(parcel, 5, this.f5395e);
        p305x4.b.b(parcel, iA);
    }
}
