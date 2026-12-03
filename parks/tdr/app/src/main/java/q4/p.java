package Q4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class p extends p074y4.a {
    public static final Parcelable.Creator<p> CREATOR = new u();
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;

    public p(boolean z, boolean z2, boolean z3, boolean z8, boolean z9, boolean z10) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z8;
        this.e = z9;
        this.f = z10;
    }

    public boolean X() {
        return this.c;
    }

    public boolean Y() {
        return this.d;
    }

    public boolean Z() {
        return this.a;
    }

    public boolean a0() {
        return this.e;
    }

    public boolean b0() {
        return this.b;
    }

    public boolean h() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.c(parcel, 1, Z());
        p074y4.b.c(parcel, 2, b0());
        p074y4.b.c(parcel, 3, X());
        p074y4.b.c(parcel, 4, Y());
        p074y4.b.c(parcel, 5, a0());
        p074y4.b.c(parcel, 6, h());
        p074y4.b.b(parcel, iA);
    }
}
