package V4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;
import p070x4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c extends p074y4.a implements f {
    public static final Parcelable.Creator<c> CREATOR = new d();
    private final List a;
    private final String b;

    public c(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // p070x4.f
    public final Status a() {
        return this.b != null ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.w(parcel, 1, list, false);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.b(parcel, iA);
    }
}
