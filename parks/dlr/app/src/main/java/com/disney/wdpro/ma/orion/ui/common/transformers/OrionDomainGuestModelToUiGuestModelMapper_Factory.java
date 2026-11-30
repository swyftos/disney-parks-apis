package com.disney.wdpro.ma.orion.ui.common.transformers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDomainGuestModelToUiGuestModelMapper_Factory implements e<OrionDomainGuestModelToUiGuestModelMapper> {

    private static final class InstanceHolder {
        static final OrionDomainGuestModelToUiGuestModelMapper_Factory INSTANCE = new OrionDomainGuestModelToUiGuestModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDomainGuestModelToUiGuestModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDomainGuestModelToUiGuestModelMapper newInstance() {
        return new OrionDomainGuestModelToUiGuestModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDomainGuestModelToUiGuestModelMapper m55get() {
        return newInstance();
    }
}
