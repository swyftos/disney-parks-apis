package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGenieLegalDetailsToScreenContentMapperV2_Factory implements e<OrionGenieLegalDetailsToScreenContentMapperV2> {

    private static final class InstanceHolder {
        static final OrionGenieLegalDetailsToScreenContentMapperV2_Factory INSTANCE = new OrionGenieLegalDetailsToScreenContentMapperV2_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGenieLegalDetailsToScreenContentMapperV2_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGenieLegalDetailsToScreenContentMapperV2 newInstance() {
        return new OrionGenieLegalDetailsToScreenContentMapperV2();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieLegalDetailsToScreenContentMapperV2 m249get() {
        return newInstance();
    }
}
