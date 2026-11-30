package com.snap.camerakit.internal;

import android.location.Location;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c30 implements mo2 {
    public final /* synthetic */ qy2 a;

    public c30(qy2 qy2Var) {
        this.a = qy2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Location location = (Location) obj;
        vc0.j(location, "location");
        this.a.g().b().accept(new vv3(location));
    }
}
