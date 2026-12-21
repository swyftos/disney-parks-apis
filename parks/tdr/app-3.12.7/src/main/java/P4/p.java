package P4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class p extends p305x4.a {
    public static final Parcelable.Creator<p> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9772f;

    public p(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f9767a = z10;
        this.f9768b = z11;
        this.f9769c = z12;
        this.f9770d = z13;
        this.f9771e = z14;
        this.f9772f = z15;
    }

    public boolean X() {
        return this.f9769c;
    }

    public boolean Y() {
        return this.f9770d;
    }

    public boolean Z() {
        return this.f9767a;
    }

    public boolean a0() {
        return this.f9771e;
    }

    public boolean b0() {
        return this.f9768b;
    }

    public boolean h() {
        return this.f9772f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.c(parcel, 1, Z());
        p305x4.b.c(parcel, 2, b0());
        p305x4.b.c(parcel, 3, X());
        p305x4.b.c(parcel, 4, Y());
        p305x4.b.c(parcel, 5, a0());
        p305x4.b.c(parcel, 6, h());
        p305x4.b.b(parcel, iA);
    }
}
