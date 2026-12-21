package p318y4;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f60920a;

    public e(PendingIntent pendingIntent) {
        this.f60920a = pendingIntent;
    }

    public PendingIntent h() {
        return this.f60920a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.s(parcel, 1, h(), i10, false);
        b.b(parcel, iA);
    }
}
