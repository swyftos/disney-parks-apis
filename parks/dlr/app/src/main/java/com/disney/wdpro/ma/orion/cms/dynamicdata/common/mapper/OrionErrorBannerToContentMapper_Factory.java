package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionErrorBannerToContentMapper_Factory implements e<OrionErrorBannerToContentMapper> {

    private static final class InstanceHolder {
        static final OrionErrorBannerToContentMapper_Factory INSTANCE = new OrionErrorBannerToContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionErrorBannerToContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionErrorBannerToContentMapper newInstance() {
        return new OrionErrorBannerToContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionErrorBannerToContentMapper m23get() {
        return newInstance();
    }
}
