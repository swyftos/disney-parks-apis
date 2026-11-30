package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexProductDetailsMapper_Factory implements e<OrionFlexProductDetailsMapper> {

    private static final class InstanceHolder {
        static final OrionFlexProductDetailsMapper_Factory INSTANCE = new OrionFlexProductDetailsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexProductDetailsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexProductDetailsMapper newInstance() {
        return new OrionFlexProductDetailsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexProductDetailsMapper m92get() {
        return newInstance();
    }
}
