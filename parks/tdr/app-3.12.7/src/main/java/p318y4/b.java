package p318y4;

import android.os.Parcel;
import android.os.Parcelable;
import p305x4.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f60918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60919b;

    public b(boolean z10, int i10) {
        this.f60918a = z10;
        this.f60919b = i10;
    }

    public int X() {
        return this.f60919b;
    }

    public boolean h() {
        return this.f60918a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.c(parcel, 1, h());
        p305x4.b.n(parcel, 2, X());
        p305x4.b.b(parcel, iA);
    }
}
