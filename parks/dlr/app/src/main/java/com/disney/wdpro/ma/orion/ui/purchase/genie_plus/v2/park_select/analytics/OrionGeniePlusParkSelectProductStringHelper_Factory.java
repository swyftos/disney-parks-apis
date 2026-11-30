package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectProductStringHelper_Factory implements e<OrionGeniePlusParkSelectProductStringHelper> {
    private final j<x> timeProvider;

    private OrionGeniePlusParkSelectProductStringHelper_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static OrionGeniePlusParkSelectProductStringHelper_Factory create(j<x> jVar) {
        return new OrionGeniePlusParkSelectProductStringHelper_Factory(jVar);
    }

    public static OrionGeniePlusParkSelectProductStringHelper newInstance(x xVar) {
        return new OrionGeniePlusParkSelectProductStringHelper(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectProductStringHelper m761get() {
        return newInstance((x) this.timeProvider.get());
    }
}
