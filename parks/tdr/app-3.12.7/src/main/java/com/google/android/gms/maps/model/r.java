package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r extends p305x4.a {
    public static final Parcelable.Creator<r> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f29446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f29447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LatLng f29448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LatLng f29449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LatLngBounds f29450e;

    public r(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f29446a = latLng;
        this.f29447b = latLng2;
        this.f29448c = latLng3;
        this.f29449d = latLng4;
        this.f29450e = latLngBounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f29446a.equals(rVar.f29446a) && this.f29447b.equals(rVar.f29447b) && this.f29448c.equals(rVar.f29448c) && this.f29449d.equals(rVar.f29449d) && this.f29450e.equals(rVar.f29450e);
    }

    public int hashCode() {
        return C2607l.b(this.f29446a, this.f29447b, this.f29448c, this.f29449d, this.f29450e);
    }

    public String toString() {
        return C2607l.c(this).a("nearLeft", this.f29446a).a("nearRight", this.f29447b).a("farLeft", this.f29448c).a("farRight", this.f29449d).a("latLngBounds", this.f29450e).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, this.f29446a, i10, false);
        p305x4.b.s(parcel, 3, this.f29447b, i10, false);
        p305x4.b.s(parcel, 4, this.f29448c, i10, false);
        p305x4.b.s(parcel, 5, this.f29449d, i10, false);
        p305x4.b.s(parcel, 6, this.f29450e, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
