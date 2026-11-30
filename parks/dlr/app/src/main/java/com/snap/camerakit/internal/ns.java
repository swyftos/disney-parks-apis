package com.snap.camerakit.internal;

import android.location.Location;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ns implements md {
    public final /* synthetic */ a13 a;

    public ns(a13 a13Var) {
        this.a = a13Var;
    }

    @Override // com.snap.camerakit.internal.md
    public final boolean a(Object obj, Object obj2) {
        Location location = (Location) obj;
        Location location2 = (Location) obj2;
        vc0.j(location, "previous");
        vc0.j(location2, "current");
        return location2.distanceTo(location) < ((pg2) this.a).b;
    }
}
