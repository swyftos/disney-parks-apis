package com.snap.camerakit.internal;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mn0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    public final mn0 a(Class cls, hx hxVar, hc hcVar) {
        this.a.put(cls, new dd0(hxVar));
        if (hcVar != null) {
            this.b.put(cls, hcVar);
        }
        return this;
    }
}
