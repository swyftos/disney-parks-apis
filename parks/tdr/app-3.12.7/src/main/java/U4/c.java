package U4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;
import p292w4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c extends p305x4.a implements f {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11724b;

    public c(List list, String str) {
        this.f11723a = list;
        this.f11724b = str;
    }

    @Override // p292w4.f
    public final Status a() {
        return this.f11724b != null ? Status.f26351f : Status.f26355j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f11723a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.w(parcel, 1, list, false);
        p305x4.b.u(parcel, 2, this.f11724b, false);
        p305x4.b.b(parcel, iA);
    }
}
