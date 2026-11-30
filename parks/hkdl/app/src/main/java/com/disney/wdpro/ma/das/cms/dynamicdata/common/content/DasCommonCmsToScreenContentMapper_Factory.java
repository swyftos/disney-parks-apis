package com.disney.wdpro.ma.das.cms.dynamicdata.common.content;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasCommonCmsToScreenContentMapper_Factory implements e<DasCommonCmsToScreenContentMapper> {

    private static final class InstanceHolder {
        static final DasCommonCmsToScreenContentMapper_Factory INSTANCE = new DasCommonCmsToScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DasCommonCmsToScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasCommonCmsToScreenContentMapper newInstance() {
        return new DasCommonCmsToScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCommonCmsToScreenContentMapper m11get() {
        return newInstance();
    }
}
