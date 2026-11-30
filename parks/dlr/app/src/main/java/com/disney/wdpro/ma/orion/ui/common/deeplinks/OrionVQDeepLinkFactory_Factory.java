package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionVQDeepLinkFactory_Factory implements e<OrionVQDeepLinkFactory> {

    private static final class InstanceHolder {
        static final OrionVQDeepLinkFactory_Factory INSTANCE = new OrionVQDeepLinkFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionVQDeepLinkFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionVQDeepLinkFactory newInstance() {
        return new OrionVQDeepLinkFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVQDeepLinkFactory m51get() {
        return newInstance();
    }
}
