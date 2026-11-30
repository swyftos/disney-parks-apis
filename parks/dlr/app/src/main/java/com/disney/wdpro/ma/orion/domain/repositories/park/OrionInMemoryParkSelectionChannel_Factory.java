package com.disney.wdpro.ma.orion.domain.repositories.park;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionInMemoryParkSelectionChannel_Factory implements e<OrionInMemoryParkSelectionChannel> {

    private static final class InstanceHolder {
        static final OrionInMemoryParkSelectionChannel_Factory INSTANCE = new OrionInMemoryParkSelectionChannel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionInMemoryParkSelectionChannel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionInMemoryParkSelectionChannel newInstance() {
        return new OrionInMemoryParkSelectionChannel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionInMemoryParkSelectionChannel m73get() {
        return newInstance();
    }
}
