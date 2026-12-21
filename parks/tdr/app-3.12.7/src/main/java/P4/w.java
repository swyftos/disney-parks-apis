package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public final class w extends p305x4.a {
    public static final Parcelable.Creator<w> CREATOR = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9780d;

    w(int i10, int i11, long j10, long j11) {
        this.f9777a = i10;
        this.f9778b = i11;
        this.f9779c = j10;
        this.f9780d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f9777a == wVar.f9777a && this.f9778b == wVar.f9778b && this.f9779c == wVar.f9779c && this.f9780d == wVar.f9780d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C2607l.b(Integer.valueOf(this.f9778b), Integer.valueOf(this.f9777a), Long.valueOf(this.f9780d), Long.valueOf(this.f9779c));
    }

    public final String toString() {
        int i10 = this.f9777a;
        int length = String.valueOf(i10).length();
        int i11 = this.f9778b;
        int length2 = String.valueOf(i11).length();
        long j10 = this.f9780d;
        int length3 = String.valueOf(j10).length();
        long j11 = this.f9779c;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j11).length());
        sb2.append("NetworkLocationStatus: Wifi status: ");
        sb2.append(i10);
        sb2.append(" Cell status: ");
        sb2.append(i11);
        sb2.append(" elapsed time NS: ");
        sb2.append(j10);
        sb2.append(" system time ms: ");
        sb2.append(j11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f9777a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f9778b);
        p305x4.b.q(parcel, 3, this.f9779c);
        p305x4.b.q(parcel, 4, this.f9780d);
        p305x4.b.b(parcel, iA);
    }
}
