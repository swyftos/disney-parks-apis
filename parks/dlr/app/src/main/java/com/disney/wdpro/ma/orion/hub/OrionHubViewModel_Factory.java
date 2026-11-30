package com.disney.wdpro.ma.orion.hub;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionHubViewModel_Factory implements e<OrionHubViewModel> {

    private static final class InstanceHolder {
        static final OrionHubViewModel_Factory INSTANCE = new OrionHubViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionHubViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionHubViewModel newInstance() {
        return new OrionHubViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubViewModel m124get() {
        return newInstance();
    }
}
