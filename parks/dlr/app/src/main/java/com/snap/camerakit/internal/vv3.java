package com.snap.camerakit.internal;

import android.location.Location;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vv3 {
    public final Location a;

    public vv3(Location location) {
        vc0.j(location, "location");
        this.a = location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vv3) && vc0.f(this.a, ((vv3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LocationData(location=" + this.a + ')';
    }
}
