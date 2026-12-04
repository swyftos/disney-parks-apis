package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1423v extends p074y4.a {
    public static final Parcelable.Creator<C1423v> CREATOR = new C1428w();
    public final String a;
    public final C1413t b;
    public final String c;
    public final long d;

    C1423v(C1423v c1423v, long j) {
        C0819m.l(c1423v);
        this.a = c1423v.a;
        this.b = c1423v.b;
        this.c = c1423v.c;
        this.d = j;
    }

    public final String toString() {
        return "origin=" + this.c + ",name=" + this.a + ",params=" + String.valueOf(this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C1428w.a(this, parcel, i);
    }

    public C1423v(String str, C1413t c1413t, String str2, long j) {
        this.a = str;
        this.b = c1413t;
        this.c = str2;
        this.d = j;
    }
}
