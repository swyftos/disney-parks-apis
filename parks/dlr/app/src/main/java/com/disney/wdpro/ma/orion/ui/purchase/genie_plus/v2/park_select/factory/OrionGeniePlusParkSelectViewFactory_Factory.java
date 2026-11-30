package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.factory;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectViewFactory_Factory implements e<OrionGeniePlusParkSelectViewFactory> {
    private final j<x> timeProvider;

    private OrionGeniePlusParkSelectViewFactory_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static OrionGeniePlusParkSelectViewFactory_Factory create(j<x> jVar) {
        return new OrionGeniePlusParkSelectViewFactory_Factory(jVar);
    }

    public static OrionGeniePlusParkSelectViewFactory newInstance(x xVar) {
        return new OrionGeniePlusParkSelectViewFactory(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectViewFactory m767get() {
        return newInstance((x) this.timeProvider.get());
    }
}
