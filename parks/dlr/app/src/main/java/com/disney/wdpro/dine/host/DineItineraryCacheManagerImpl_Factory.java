package com.disney.wdpro.dine.host;

import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineItineraryCacheManagerImpl_Factory implements e<DineItineraryCacheManagerImpl> {
    private final j<StickyEventBus> busProvider;

    private DineItineraryCacheManagerImpl_Factory(j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static DineItineraryCacheManagerImpl_Factory create(j<StickyEventBus> jVar) {
        return new DineItineraryCacheManagerImpl_Factory(jVar);
    }

    public static DineItineraryCacheManagerImpl newInstance(StickyEventBus stickyEventBus) {
        return new DineItineraryCacheManagerImpl(stickyEventBus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineItineraryCacheManagerImpl m88get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }
}
