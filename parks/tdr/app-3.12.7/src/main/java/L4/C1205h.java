package L4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: renamed from: L4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1205h extends p305x4.a {
    public static final Parcelable.Creator<C1205h> CREATOR = new C1216i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6323b;

    public C1205h() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1205h)) {
            return false;
        }
        C1205h c1205h = (C1205h) obj;
        return this.f6322a == c1205h.f6322a && C2607l.a(Boolean.valueOf(this.f6323b), Boolean.valueOf(c1205h.f6323b));
    }

    public final int hashCode() {
        return C2607l.b(Integer.valueOf(this.f6322a), Boolean.valueOf(this.f6323b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 2, this.f6322a);
        p305x4.b.c(parcel, 3, this.f6323b);
        p305x4.b.b(parcel, iA);
    }

    public C1205h(int i10, boolean z10) {
        this.f6322a = i10;
        this.f6323b = z10;
    }
}
