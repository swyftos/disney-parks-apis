package com.disney.wdpro.ma.orion.ui.before_we_get_started.helper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBeforeWeGetStartedHelperImpl_Factory implements e<OrionBeforeWeGetStartedHelperImpl> {

    private static final class InstanceHolder {
        static final OrionBeforeWeGetStartedHelperImpl_Factory INSTANCE = new OrionBeforeWeGetStartedHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionBeforeWeGetStartedHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionBeforeWeGetStartedHelperImpl newInstance() {
        return new OrionBeforeWeGetStartedHelperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBeforeWeGetStartedHelperImpl m5get() {
        return newInstance();
    }
}
