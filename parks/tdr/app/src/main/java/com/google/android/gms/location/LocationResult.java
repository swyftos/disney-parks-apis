package com.google.android.gms.location;

import Q4.v;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class LocationResult extends p074y4.a implements ReflectedParcelable {
    private final List a;
    static final List b = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new c();

    LocationResult(List list) {
        this.a = list;
    }

    public List<Location> X() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (Build.VERSION.SDK_INT >= 31) {
            return this.a.equals(locationResult.a);
        }
        if (this.a.size() != locationResult.a.size()) {
            return false;
        }
        Iterator it = locationResult.a.iterator();
        for (Location location : this.a) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !C0818l.a(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public Location h() {
        int size = this.a.size();
        if (size == 0) {
            return null;
        }
        return (Location) this.a.get(size - 1);
    }

    public int hashCode() {
        return C0818l.b(this.a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocationResult");
        int i = v.d;
        List list = this.a;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            v.a((Location) it.next(), sb);
            sb.append(", ");
            z = true;
        }
        if (z) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.y(parcel, 1, X(), false);
        p074y4.b.b(parcel, iA);
    }
}
