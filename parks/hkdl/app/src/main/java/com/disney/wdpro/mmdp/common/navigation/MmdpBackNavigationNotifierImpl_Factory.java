package com.disney.wdpro.mmdp.common.navigation;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpBackNavigationNotifierImpl_Factory implements e<MmdpBackNavigationNotifierImpl> {

    private static final class InstanceHolder {
        static final MmdpBackNavigationNotifierImpl_Factory INSTANCE = new MmdpBackNavigationNotifierImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpBackNavigationNotifierImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpBackNavigationNotifierImpl newInstance() {
        return new MmdpBackNavigationNotifierImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpBackNavigationNotifierImpl m63get() {
        return newInstance();
    }
}
