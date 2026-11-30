package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationContactAccessibilityDA_Factory implements e<ReservationContactAccessibilityDA> {

    private static final class InstanceHolder {
        static final ReservationContactAccessibilityDA_Factory INSTANCE = new ReservationContactAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationContactAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationContactAccessibilityDA newInstance() {
        return new ReservationContactAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationContactAccessibilityDA m235get() {
        return newInstance();
    }
}
