package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCommonLoaderContentMapper_Factory implements e<OrionCommonLoaderContentMapper> {

    private static final class InstanceHolder {
        static final OrionCommonLoaderContentMapper_Factory INSTANCE = new OrionCommonLoaderContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionCommonLoaderContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionCommonLoaderContentMapper newInstance() {
        return new OrionCommonLoaderContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonLoaderContentMapper m221get() {
        return newInstance();
    }
}
