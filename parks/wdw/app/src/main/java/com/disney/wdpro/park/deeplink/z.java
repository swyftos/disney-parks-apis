package com.disney.wdpro.park.deeplink;

import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class z implements jm0.e<y> {
    private final jm0.j<List<u>> parkLocationsProvider;

    private z(jm0.j<List<u>> jVar) {
        this.parkLocationsProvider = jVar;
    }

    public static z a(jm0.j<List<u>> jVar) {
        return new z(jVar);
    }

    public static y c(List<u> list) {
        return new y(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((List) this.parkLocationsProvider.get());
    }
}
