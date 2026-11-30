package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionImportantDetailsToContentMapper_Factory implements e<OrionImportantDetailsToContentMapper> {

    private static final class InstanceHolder {
        static final OrionImportantDetailsToContentMapper_Factory INSTANCE = new OrionImportantDetailsToContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionImportantDetailsToContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionImportantDetailsToContentMapper newInstance() {
        return new OrionImportantDetailsToContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionImportantDetailsToContentMapper m24get() {
        return newInstance();
    }
}
