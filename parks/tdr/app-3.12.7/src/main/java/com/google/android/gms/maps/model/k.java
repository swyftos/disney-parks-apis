package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class k extends p305x4.a {
    public static final Parcelable.Creator<k> CREATOR = new C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29428b;

    public k(String str, float f10) {
        this.f29427a = str;
        this.f29428b = (((double) f10) <= 0.0d ? (f10 % 360.0f) + 360.0f : f10) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f29427a.equals(kVar.f29427a) && Float.floatToIntBits(this.f29428b) == Float.floatToIntBits(kVar.f29428b);
    }

    public int hashCode() {
        return C2607l.b(this.f29427a, Float.valueOf(this.f29428b));
    }

    public String toString() {
        return C2607l.c(this).a("panoId", this.f29427a).a("bearing", Float.valueOf(this.f29428b)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, this.f29427a, false);
        p305x4.b.j(parcel, 3, this.f29428b);
        p305x4.b.b(parcel, iA);
    }
}
