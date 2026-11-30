package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import com.squareup.otto.Bus;
import jm0.e;
import jm0.j;
import qo.c;

/* JADX INFO: loaded from: classes3.dex */
public final class FindResortOnMapProvider_Factory implements e<FindResortOnMapProvider> {
    private final j<c> actionLocationTrackerProvider;
    private final j<Bus> busProvider;

    private FindResortOnMapProvider_Factory(j<c> jVar, j<Bus> jVar2) {
        this.actionLocationTrackerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static FindResortOnMapProvider_Factory create(j<c> jVar, j<Bus> jVar2) {
        return new FindResortOnMapProvider_Factory(jVar, jVar2);
    }

    public static FindResortOnMapProvider newInstance(c cVar, Bus bus) {
        return new FindResortOnMapProvider(cVar, bus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindResortOnMapProvider m391get() {
        return newInstance((c) this.actionLocationTrackerProvider.get(), (Bus) this.busProvider.get());
    }
}
