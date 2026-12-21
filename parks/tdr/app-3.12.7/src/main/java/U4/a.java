package U4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p292w4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a extends p305x4.a implements f {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f11722c;

    public a() {
        this(2, 0, null);
    }

    @Override // p292w4.f
    public final Status a() {
        return this.f11721b == 0 ? Status.f26351f : Status.f26355j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f11720a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f11721b);
        p305x4.b.s(parcel, 3, this.f11722c, i10, false);
        p305x4.b.b(parcel, iA);
    }

    a(int i10, int i11, Intent intent) {
        this.f11720a = i10;
        this.f11721b = i11;
        this.f11722c = intent;
    }
}
