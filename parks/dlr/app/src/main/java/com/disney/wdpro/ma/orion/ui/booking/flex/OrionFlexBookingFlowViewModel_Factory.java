package com.disney.wdpro.ma.orion.ui.booking.flex;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingFlowViewModel_Factory implements e<OrionFlexBookingFlowViewModel> {

    private static final class InstanceHolder {
        static final OrionFlexBookingFlowViewModel_Factory INSTANCE = new OrionFlexBookingFlowViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexBookingFlowViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexBookingFlowViewModel newInstance() {
        return new OrionFlexBookingFlowViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexBookingFlowViewModel m32get() {
        return newInstance();
    }
}
