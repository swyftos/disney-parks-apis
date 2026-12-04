package Q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class o extends p074y4.a implements p070x4.f {
    public static final Parcelable.Creator<o> CREATOR = new t();
    private final Status a;
    private final p b;

    public o(Status status, p pVar) {
        this.a = status;
        this.b = pVar;
    }

    @Override // p070x4.f
    public Status a() {
        return this.a;
    }

    public p h() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, a(), i, false);
        p074y4.b.s(parcel, 2, h(), i, false);
        p074y4.b.b(parcel, iA);
    }
}
