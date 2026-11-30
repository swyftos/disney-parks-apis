package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasPrimarySelectionCmsToSpecficContentMapper_Factory implements e<DasPrimarySelectionCmsToSpecficContentMapper> {

    private static final class InstanceHolder {
        static final DasPrimarySelectionCmsToSpecficContentMapper_Factory INSTANCE = new DasPrimarySelectionCmsToSpecficContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DasPrimarySelectionCmsToSpecficContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasPrimarySelectionCmsToSpecficContentMapper newInstance() {
        return new DasPrimarySelectionCmsToSpecficContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionCmsToSpecficContentMapper m45get() {
        return newInstance();
    }
}
