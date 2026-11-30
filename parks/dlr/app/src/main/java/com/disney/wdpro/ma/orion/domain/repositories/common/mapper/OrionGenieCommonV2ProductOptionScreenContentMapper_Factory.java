package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGenieCommonV2ProductOptionScreenContentMapper_Factory implements e<OrionGenieCommonV2ProductOptionScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionGenieCommonV2ProductOptionScreenContentMapper_Factory INSTANCE = new OrionGenieCommonV2ProductOptionScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGenieCommonV2ProductOptionScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGenieCommonV2ProductOptionScreenContentMapper newInstance() {
        return new OrionGenieCommonV2ProductOptionScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieCommonV2ProductOptionScreenContentMapper m22get() {
        return newInstance();
    }
}
