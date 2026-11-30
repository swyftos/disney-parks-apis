package com.disney.wdpro.ma.orion.ui.di;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkHelper_Factory implements tk0.e<OrionDeepLinkHelper> {

    private static final class InstanceHolder {
        static final OrionDeepLinkHelper_Factory INSTANCE = new OrionDeepLinkHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDeepLinkHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDeepLinkHelper newInstance() {
        return new OrionDeepLinkHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeepLinkHelper m199get() {
        return newInstance();
    }
}
