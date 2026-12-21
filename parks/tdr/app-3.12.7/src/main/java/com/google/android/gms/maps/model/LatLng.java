package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class LatLng extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f29389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f29390b;

    public LatLng(double d10, double d11) {
        if (d11 < -180.0d || d11 >= 180.0d) {
            this.f29390b = ((((d11 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f29390b = d11;
        }
        this.f29389a = Math.max(-90.0d, Math.min(90.0d, d10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f29389a) == Double.doubleToLongBits(latLng.f29389a) && Double.doubleToLongBits(this.f29390b) == Double.doubleToLongBits(latLng.f29390b);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f29389a);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f29390b);
        return ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public String toString() {
        return "lat/lng: (" + this.f29389a + "," + this.f29390b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.h(parcel, 2, this.f29389a);
        p305x4.b.h(parcel, 3, this.f29390b);
        p305x4.b.b(parcel, iA);
    }
}
