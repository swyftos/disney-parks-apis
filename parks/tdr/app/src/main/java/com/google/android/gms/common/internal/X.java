package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X extends p074y4.a {
    public static final Parcelable.Creator<X> CREATOR = new Y();
    Bundle a;
    com.google.android.gms.common.d[] b;
    int c;
    C0811e d;

    X(Bundle bundle, com.google.android.gms.common.d[] dVarArr, int i, C0811e c0811e) {
        this.a = bundle;
        this.b = dVarArr;
        this.c = i;
        this.d = c0811e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.e(parcel, 1, this.a, false);
        p074y4.b.x(parcel, 2, this.b, i, false);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.s(parcel, 4, this.d, i, false);
        p074y4.b.b(parcel, iA);
    }

    public X() {
    }
}
