package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public FdsFinderCmsToScreenContentMapper m235get() {
        return newInstance();
    }
}
