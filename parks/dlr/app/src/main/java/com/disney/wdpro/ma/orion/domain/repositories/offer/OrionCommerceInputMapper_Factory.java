package com.disney.wdpro.ma.orion.domain.repositories.offer;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionCommerceInputMapper_Factory implements e<OrionCommerceInputMapper> {

    private static final class InstanceHolder {
        static final OrionCommerceInputMapper_Factory INSTANCE = new OrionCommerceInputMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionCommerceInputMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionCommerceInputMapper newInstance() {
        return new OrionCommerceInputMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommerceInputMapper m61get() {
        return newInstance();
    }
}
