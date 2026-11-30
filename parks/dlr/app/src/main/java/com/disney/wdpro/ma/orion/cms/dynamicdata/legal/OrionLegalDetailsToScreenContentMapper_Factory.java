package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionLegalDetailsToScreenContentMapper_Factory implements e<OrionLegalDetailsToScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionLegalDetailsToScreenContentMapper_Factory INSTANCE = new OrionLegalDetailsToScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionLegalDetailsToScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionLegalDetailsToScreenContentMapper newInstance() {
        return new OrionLegalDetailsToScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsToScreenContentMapper m194get() {
        return newInstance();
    }
}
