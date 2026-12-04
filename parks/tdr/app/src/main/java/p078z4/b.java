package p078z4;

import android.os.Parcel;
import android.os.Parcelable;
import p074y4.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new i();
    private final boolean a;
    private final int b;

    public b(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public int X() {
        return this.b;
    }

    public boolean h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.c(parcel, 1, h());
        p074y4.b.n(parcel, 2, X());
        p074y4.b.b(parcel, iA);
    }
}
