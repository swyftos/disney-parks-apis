package com.disney.wdpro.ma.orion.ui.jam.commons.providers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestDefaultSortingProvider_Factory implements e<OrionGuestDefaultSortingProvider> {

    private static final class InstanceHolder {
        static final OrionGuestDefaultSortingProvider_Factory INSTANCE = new OrionGuestDefaultSortingProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGuestDefaultSortingProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGuestDefaultSortingProvider newInstance() {
        return new OrionGuestDefaultSortingProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestDefaultSortingProvider m453get() {
        return newInstance();
    }
}
