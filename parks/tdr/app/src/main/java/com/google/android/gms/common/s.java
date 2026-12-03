package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class s extends p074y4.a {
    public static final Parcelable.Creator<s> CREATOR = new t();
    private final boolean a;
    private final String b;
    private final int c;
    private final int d;

    s(boolean z, String str, int i, int i2) {
        this.a = z;
        this.b = str;
        this.c = A.a(i) - 1;
        this.d = m.a(i2) - 1;
    }

    public final boolean X() {
        return this.a;
    }

    public final int Y() {
        return m.a(this.d);
    }

    public final int Z() {
        return A.a(this.c);
    }

    public final String h() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.c(parcel, 1, this.a);
        p074y4.b.u(parcel, 2, this.b, false);
        p074y4.b.n(parcel, 3, this.c);
        p074y4.b.n(parcel, 4, this.d);
        p074y4.b.b(parcel, iA);
    }
}
