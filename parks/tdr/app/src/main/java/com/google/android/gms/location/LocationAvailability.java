package com.google.android.gms.location;

import Q4.w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class LocationAvailability extends p074y4.a implements ReflectedParcelable {
    private final int a;
    private final int b;
    private final long c;
    final int d;
    private final w[] e;
    public static final LocationAvailability f = new LocationAvailability(0, 1, 1, 0, null, true);
    public static final LocationAvailability g = new LocationAvailability(1000, 1, 1, 0, null, false);
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new a();

    LocationAvailability(int i, int i2, int i3, long j, w[] wVarArr, boolean z) {
        this.d = i < 1000 ? 0 : 1000;
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.e = wVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.a == locationAvailability.a && this.b == locationAvailability.b && this.c == locationAvailability.c && this.d == locationAvailability.d && Arrays.equals(this.e, locationAvailability.e)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.d < 1000;
    }

    public int hashCode() {
        return C0818l.b(Integer.valueOf(this.d));
    }

    public String toString() {
        boolean zH = h();
        StringBuilder sb = new StringBuilder(String.valueOf(zH).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(zH);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, i2);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.q(parcel, 3, this.c);
        p074y4.b.n(parcel, 4, this.d);
        p074y4.b.x(parcel, 5, this.e, i, false);
        p074y4.b.c(parcel, 6, h());
        p074y4.b.b(parcel, iA);
    }
}
