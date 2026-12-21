package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p292w4.f;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b0 extends a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f26935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f26934b = new b0(Status.f26351f);
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    public b0(Status status) {
        this.f26935a = status;
    }

    @Override // p292w4.f
    public final Status a() {
        return this.f26935a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.s(parcel, 1, this.f26935a, i10, false);
        b.b(parcel, iA);
    }
}
