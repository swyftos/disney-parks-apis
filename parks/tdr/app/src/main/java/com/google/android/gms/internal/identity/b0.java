package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p070x4.f;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b0 extends a implements f {
    private final Status a;
    public static final b0 b = new b0(Status.f);
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    public b0(Status status) {
        this.a = status;
    }

    @Override // p070x4.f
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b.a(parcel);
        b.s(parcel, 1, this.a, i, false);
        b.b(parcel, iA);
    }
}
