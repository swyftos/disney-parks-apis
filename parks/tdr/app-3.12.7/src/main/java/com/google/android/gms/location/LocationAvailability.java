package com.google.android.gms.location;

import P4.w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class LocationAvailability extends p305x4.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f29298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f29299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w[] f29300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LocationAvailability f29294f = new LocationAvailability(0, 1, 1, 0, null, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LocationAvailability f29295g = new LocationAvailability(1000, 1, 1, 0, null, false);
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new a();

    LocationAvailability(int i10, int i11, int i12, long j10, w[] wVarArr, boolean z10) {
        this.f29299d = i10 < 1000 ? 0 : 1000;
        this.f29296a = i11;
        this.f29297b = i12;
        this.f29298c = j10;
        this.f29300e = wVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f29296a == locationAvailability.f29296a && this.f29297b == locationAvailability.f29297b && this.f29298c == locationAvailability.f29298c && this.f29299d == locationAvailability.f29299d && Arrays.equals(this.f29300e, locationAvailability.f29300e)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f29299d < 1000;
    }

    public int hashCode() {
        return C2607l.b(Integer.valueOf(this.f29299d));
    }

    public String toString() {
        boolean zH = h();
        StringBuilder sb2 = new StringBuilder(String.valueOf(zH).length() + 22);
        sb2.append("LocationAvailability[");
        sb2.append(zH);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f29296a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f29297b);
        p305x4.b.q(parcel, 3, this.f29298c);
        p305x4.b.n(parcel, 4, this.f29299d);
        p305x4.b.x(parcel, 5, this.f29300e, i10, false);
        p305x4.b.c(parcel, 6, h());
        p305x4.b.b(parcel, iA);
    }
}
