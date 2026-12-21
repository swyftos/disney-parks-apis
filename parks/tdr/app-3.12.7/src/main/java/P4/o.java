package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o extends p305x4.a implements p292w4.f {
    public static final Parcelable.Creator<o> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f9765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f9766b;

    public o(Status status, p pVar) {
        this.f9765a = status;
        this.f9766b = pVar;
    }

    @Override // p292w4.f
    public Status a() {
        return this.f9765a;
    }

    public p h() {
        return this.f9766b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, a(), i10, false);
        p305x4.b.s(parcel, 2, h(), i10, false);
        p305x4.b.b(parcel, iA);
    }
}
