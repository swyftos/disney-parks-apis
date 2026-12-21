package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class LatLngBounds extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f29391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f29392b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f29393a = Double.POSITIVE_INFINITY;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f29394b = Double.NEGATIVE_INFINITY;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f29395c = Double.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f29396d = Double.NaN;

        public LatLngBounds a() {
            C2608m.q(!Double.isNaN(this.f29395c), "no included points");
            return new LatLngBounds(new LatLng(this.f29393a, this.f29395c), new LatLng(this.f29394b, this.f29396d));
        }

        public a b(LatLng latLng) {
            C2608m.m(latLng, "point must not be null");
            this.f29393a = Math.min(this.f29393a, latLng.f29389a);
            this.f29394b = Math.max(this.f29394b, latLng.f29389a);
            double d10 = latLng.f29390b;
            if (Double.isNaN(this.f29395c)) {
                this.f29395c = d10;
                this.f29396d = d10;
                return this;
            }
            double d11 = this.f29395c;
            double d12 = this.f29396d;
            if (d11 > d12 ? !(d11 <= d10 || d10 <= d12) : !(d11 <= d10 && d10 <= d12)) {
                Parcelable.Creator<LatLngBounds> creator = LatLngBounds.CREATOR;
                if (((d11 - d10) + 360.0d) % 360.0d < ((d10 - d12) + 360.0d) % 360.0d) {
                    this.f29395c = d10;
                    return this;
                }
                this.f29396d = d10;
            }
            return this;
        }
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        C2608m.m(latLng, "southwest must not be null.");
        C2608m.m(latLng2, "northeast must not be null.");
        double d10 = latLng2.f29389a;
        double d11 = latLng.f29389a;
        C2608m.c(d10 >= d11, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d11), Double.valueOf(latLng2.f29389a));
        this.f29391a = latLng;
        this.f29392b = latLng2;
    }

    private final boolean Z(double d10) {
        double d11 = this.f29391a.f29390b;
        double d12 = this.f29392b.f29390b;
        if (d11 <= d12) {
            return d11 <= d10 && d10 <= d12;
        }
        return d11 <= d10 || d10 <= d12;
    }

    public static a h() {
        return new a();
    }

    public boolean X(LatLng latLng) {
        LatLng latLng2 = (LatLng) C2608m.m(latLng, "point must not be null.");
        double d10 = latLng2.f29389a;
        return this.f29391a.f29389a <= d10 && d10 <= this.f29392b.f29389a && Z(latLng2.f29390b);
    }

    public LatLng Y() {
        LatLng latLng = this.f29391a;
        double d10 = latLng.f29389a;
        LatLng latLng2 = this.f29392b;
        double d11 = (d10 + latLng2.f29389a) / 2.0d;
        double d12 = latLng2.f29390b;
        double d13 = latLng.f29390b;
        if (d13 > d12) {
            d12 += 360.0d;
        }
        return new LatLng(d11, (d12 + d13) / 2.0d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f29391a.equals(latLngBounds.f29391a) && this.f29392b.equals(latLngBounds.f29392b);
    }

    public int hashCode() {
        return C2607l.b(this.f29391a, this.f29392b);
    }

    public String toString() {
        return C2607l.c(this).a("southwest", this.f29391a).a("northeast", this.f29392b).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, this.f29391a, i10, false);
        p305x4.b.s(parcel, 3, this.f29392b, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
