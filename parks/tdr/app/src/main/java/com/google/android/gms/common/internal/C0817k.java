package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0817k extends p074y4.a {
    public static final Parcelable.Creator<C0817k> CREATOR = new G();
    private final int a;
    private final int b;
    private final int c;
    private final long d;
    private final long e;
    private final String f;
    private final String g;
    private final int h;
    private final int i;

    public C0817k(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i9) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.q(parcel, 4, this.d);
        p074y4.b.q(parcel, 5, this.e);
        p074y4.b.u(parcel, 6, this.f, false);
        p074y4.b.u(parcel, 7, this.g, false);
        p074y4.b.n(parcel, 8, this.h);
        p074y4.b.n(parcel, 9, this.i);
        p074y4.b.b(parcel, iA);
    }
}
