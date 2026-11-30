package com.disney.wdpro.dinecheckin.dine.header;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class HeaderViewModel_Factory implements e<HeaderViewModel> {

    private static final class InstanceHolder {
        static final HeaderViewModel_Factory INSTANCE = new HeaderViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static HeaderViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HeaderViewModel newInstance() {
        return new HeaderViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderViewModel m139get() {
        return newInstance();
    }
}
