package V4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p070x4.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a extends p074y4.a implements f {
    public static final Parcelable.Creator<a> CREATOR = new b();
    final int a;
    private int b;
    private Intent c;

    public a() {
        this(2, 0, null);
    }

    @Override // p070x4.f
    public final Status a() {
        return this.b == 0 ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.s(parcel, 3, this.c, i, false);
        p074y4.b.b(parcel, iA);
    }

    a(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }
}
