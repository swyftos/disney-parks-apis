package com.disney.wdpro.opp.dine.common;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class LocationHelperImpl_Factory implements tk0.e<LocationHelperImpl> {

    private static final class InstanceHolder {
        static final LocationHelperImpl_Factory INSTANCE = new LocationHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LocationHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocationHelperImpl newInstance() {
        return new LocationHelperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationHelperImpl m996get() {
        return newInstance();
    }
}
