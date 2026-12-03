package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y extends p074y4.a {
    public static final Parcelable.Creator<Y> CREATOR = new Z();
    public final long a;
    public final long b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final Bundle g;
    public final String h;

    public Y(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bundle;
        this.h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.q(parcel, 1, this.a);
        p074y4.b.q(parcel, 2, this.b);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.u(parcel, 4, this.d, false);
        p074y4.b.u(parcel, 5, this.e, false);
        p074y4.b.u(parcel, 6, this.f, false);
        p074y4.b.e(parcel, 7, this.g, false);
        p074y4.b.u(parcel, 8, this.h, false);
        p074y4.b.b(parcel, iA);
    }
}
