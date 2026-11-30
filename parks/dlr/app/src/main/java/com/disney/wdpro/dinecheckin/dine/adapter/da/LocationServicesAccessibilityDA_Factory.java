package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class LocationServicesAccessibilityDA_Factory implements e<LocationServicesAccessibilityDA> {

    private static final class InstanceHolder {
        static final LocationServicesAccessibilityDA_Factory INSTANCE = new LocationServicesAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static LocationServicesAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocationServicesAccessibilityDA newInstance() {
        return new LocationServicesAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesAccessibilityDA m123get() {
        return newInstance();
    }
}
