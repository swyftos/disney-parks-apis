package p078z4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h extends p074y4.a {
    public static final Parcelable.Creator<h> CREATOR = new m();
    private final int a;
    private final int b;
    private final Long c;
    private final Long d;
    private final int e;
    private final a f;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {
        private final long a;
        private final long b;

        a(long j, long j2) {
            C0819m.o(j2);
            this.a = j;
            this.b = j2;
        }
    }

    public h(int i, int i2, Long l, Long l2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = l;
        this.d = l2;
        this.e = i3;
        this.f = (l == null || l2 == null || l2.longValue() == 0) ? null : new a(l.longValue(), l2.longValue());
    }

    public int X() {
        return this.b;
    }

    public int Y() {
        return this.a;
    }

    public int h() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = b.a(parcel);
        b.n(parcel, 1, Y());
        b.n(parcel, 2, X());
        b.r(parcel, 3, this.c, false);
        b.r(parcel, 4, this.d, false);
        b.n(parcel, 5, h());
        b.b(parcel, iA);
    }
}
