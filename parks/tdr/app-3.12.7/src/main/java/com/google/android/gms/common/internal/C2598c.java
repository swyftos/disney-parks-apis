package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2598c extends p305x4.a {
    public static final Parcelable.Creator<C2598c> CREATOR = new C2615u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26672b;

    public C2598c(int i10, String str) {
        this.f26671a = i10;
        this.f26672b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2598c)) {
            return false;
        }
        C2598c c2598c = (C2598c) obj;
        return c2598c.f26671a == this.f26671a && C2607l.a(c2598c.f26672b, this.f26672b);
    }

    public final int hashCode() {
        return this.f26671a;
    }

    public final String toString() {
        return this.f26671a + ":" + this.f26672b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26671a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.u(parcel, 2, this.f26672b, false);
        p305x4.b.b(parcel, iA);
    }
}
