package com.disney.wdpro.ma.detail.ui.detail.mappers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAEntitlementParkModelToMAReplacementParkInfoMapper_Factory implements e<MAEntitlementParkModelToMAReplacementParkInfoMapper> {

    private static final class InstanceHolder {
        static final MAEntitlementParkModelToMAReplacementParkInfoMapper_Factory INSTANCE = new MAEntitlementParkModelToMAReplacementParkInfoMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MAEntitlementParkModelToMAReplacementParkInfoMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAEntitlementParkModelToMAReplacementParkInfoMapper newInstance() {
        return new MAEntitlementParkModelToMAReplacementParkInfoMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementParkModelToMAReplacementParkInfoMapper m107get() {
        return newInstance();
    }
}
