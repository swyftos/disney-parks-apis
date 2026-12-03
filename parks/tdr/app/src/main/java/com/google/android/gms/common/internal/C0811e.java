package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0811e extends p074y4.a {
    public static final Parcelable.Creator<C0811e> CREATOR = new Z();
    private final C0821o a;
    private final boolean b;
    private final boolean c;
    private final int[] d;
    private final int e;
    private final int[] f;

    public C0811e(C0821o c0821o, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = c0821o;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    public int[] X() {
        return this.d;
    }

    public int[] Y() {
        return this.f;
    }

    public boolean Z() {
        return this.b;
    }

    public boolean a0() {
        return this.c;
    }

    public final C0821o b0() {
        return this.a;
    }

    public int h() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 1, this.a, i, false);
        p074y4.b.c(parcel, 2, Z());
        p074y4.b.c(parcel, 3, a0());
        p074y4.b.o(parcel, 4, X(), false);
        p074y4.b.n(parcel, 5, h());
        p074y4.b.o(parcel, 6, Y(), false);
        p074y4.b.b(parcel, iA);
    }
}
