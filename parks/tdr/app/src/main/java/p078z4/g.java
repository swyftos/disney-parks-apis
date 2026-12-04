package p078z4;

import android.os.Parcel;
import android.os.Parcelable;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g extends a {
    public static final Parcelable.Creator<g> CREATOR = new l();
    private final int a;
    private final boolean b;

    public g(int i) {
        this(i, false);
    }

    public final boolean X() {
        return this.b;
    }

    public int h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = b.a(parcel);
        b.n(parcel, 1, h());
        b.c(parcel, 2, this.b);
        b.b(parcel, iA);
    }

    public g(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
