package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vv5 implements pq2 {
    public final /* synthetic */ ev1 a;

    public vv5(ev1 ev1Var) {
        this.a = ev1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Serializable serializable = (Serializable) obj;
        vc0.j(serializable, Analytics.DataStore.COLUMN);
        boolean z = serializable instanceof String;
        ev1 ev1Var = this.a;
        if (z) {
            return serializable;
        }
        throw new IllegalArgumentException(("Can not cast " + serializable + " to " + ez1.b(String.class) + " for key: " + ev1Var).toString());
    }
}
