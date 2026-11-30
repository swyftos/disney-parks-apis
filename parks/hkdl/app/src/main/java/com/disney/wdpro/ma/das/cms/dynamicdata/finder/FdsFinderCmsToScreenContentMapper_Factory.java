package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class FdsFinderCmsToScreenContentMapper_Factory implements e<FdsFinderCmsToScreenContentMapper> {

    private static final class InstanceHolder {
        static final FdsFinderCmsToScreenContentMapper_Factory INSTANCE = new FdsFinderCmsToScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static FdsFinderCmsToScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FdsFinderCmsToScreenContentMapper newInstance() {
        return new FdsFinderCmsToScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsFinderCmsToScreenContentMapper m38get() {
        return newInstance();
    }
}
