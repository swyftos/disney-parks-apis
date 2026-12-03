package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0821o extends p074y4.a {
    public static final Parcelable.Creator<C0821o> CREATOR = new O();
    private final int a;
    private final boolean b;
    private final boolean c;
    private final int d;
    private final int e;

    public C0821o(int i, boolean z, boolean z2, int i2, int i3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    public int X() {
        return this.e;
    }

    public boolean Y() {
        return this.b;
    }

    public boolean Z() {
        return this.c;
    }

    public int a0() {
        return this.a;
    }

    public int h() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, a0());
        p074y4.b.c(parcel, 2, Y());
        p074y4.b.c(parcel, 3, Z());
        p074y4.b.n(parcel, 4, h());
        p074y4.b.n(parcel, 5, X());
        p074y4.b.b(parcel, iA);
    }
}
