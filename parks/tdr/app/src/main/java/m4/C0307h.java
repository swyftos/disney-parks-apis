package M4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: renamed from: M4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0307h extends p074y4.a {
    public static final Parcelable.Creator<C0307h> CREATOR = new C0318i();
    public int a;
    public boolean b;

    public C0307h() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0307h)) {
            return false;
        }
        C0307h c0307h = (C0307h) obj;
        return this.a == c0307h.a && C0818l.a(Boolean.valueOf(this.b), Boolean.valueOf(c0307h.b));
    }

    public final int hashCode() {
        return C0818l.b(Integer.valueOf(this.a), Boolean.valueOf(this.b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 2, this.a);
        p074y4.b.c(parcel, 3, this.b);
        p074y4.b.b(parcel, iA);
    }

    public C0307h(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
