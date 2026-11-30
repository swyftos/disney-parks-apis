package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FacilityDetailsAccessibilityDA_Factory implements e<FacilityDetailsAccessibilityDA> {

    private static final class InstanceHolder {
        static final FacilityDetailsAccessibilityDA_Factory INSTANCE = new FacilityDetailsAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static FacilityDetailsAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FacilityDetailsAccessibilityDA newInstance() {
        return new FacilityDetailsAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityDetailsAccessibilityDA m233get() {
        return newInstance();
    }
}
