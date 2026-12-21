package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class l extends p305x4.a {
    public static final Parcelable.Creator<l> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k[] f29429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f29430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29431c;

    public l(k[] kVarArr, LatLng latLng, String str) {
        this.f29429a = kVarArr;
        this.f29430b = latLng;
        this.f29431c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f29431c.equals(lVar.f29431c) && this.f29430b.equals(lVar.f29430b);
    }

    public int hashCode() {
        return C2607l.b(this.f29430b, this.f29431c);
    }

    public String toString() {
        return C2607l.c(this).a("panoId", this.f29431c).a("position", this.f29430b.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.x(parcel, 2, this.f29429a, i10, false);
        p305x4.b.s(parcel, 3, this.f29430b, i10, false);
        p305x4.b.u(parcel, 4, this.f29431c, false);
        p305x4.b.b(parcel, iA);
    }
}
