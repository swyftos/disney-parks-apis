package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public DasPrimarySelectionCmsToSpecficContentMapper m242get() {
        return newInstance();
    }
}
