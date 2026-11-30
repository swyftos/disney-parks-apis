package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionCommonScreenContentMapper_Factory implements e<OrionCommonScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionCommonScreenContentMapper_Factory INSTANCE = new OrionCommonScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionCommonScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionCommonScreenContentMapper newInstance() {
        return new OrionCommonScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonScreenContentMapper m20get() {
        return newInstance();
    }
}
