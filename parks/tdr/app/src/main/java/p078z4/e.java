package p078z4;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new j();
    private final PendingIntent a;

    public e(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    public PendingIntent h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = b.a(parcel);
        b.s(parcel, 1, h(), i, false);
        b.b(parcel, iA);
    }
}
