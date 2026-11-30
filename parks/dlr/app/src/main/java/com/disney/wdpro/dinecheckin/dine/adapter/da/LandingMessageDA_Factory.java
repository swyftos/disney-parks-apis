package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class LandingMessageDA_Factory implements e<LandingMessageDA> {

    private static final class InstanceHolder {
        static final LandingMessageDA_Factory INSTANCE = new LandingMessageDA_Factory();

        private InstanceHolder() {
        }
    }

    public static LandingMessageDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LandingMessageDA newInstance() {
        return new LandingMessageDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LandingMessageDA m121get() {
        return newInstance();
    }
}
