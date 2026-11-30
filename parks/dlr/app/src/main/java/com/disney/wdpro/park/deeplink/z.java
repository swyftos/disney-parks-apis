package com.disney.wdpro.park.deeplink;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class z implements tk0.e<y> {
    private final tk0.j<List<u>> parkLocationsProvider;

    private z(tk0.j<List<u>> jVar) {
        this.parkLocationsProvider = jVar;
    }

    public static z a(tk0.j<List<u>> jVar) {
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
