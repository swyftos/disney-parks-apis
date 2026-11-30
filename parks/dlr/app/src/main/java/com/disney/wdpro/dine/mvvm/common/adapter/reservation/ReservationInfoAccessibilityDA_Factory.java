package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationInfoAccessibilityDA_Factory implements e<ReservationInfoAccessibilityDA> {

    private static final class InstanceHolder {
        static final ReservationInfoAccessibilityDA_Factory INSTANCE = new ReservationInfoAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationInfoAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationInfoAccessibilityDA newInstance() {
        return new ReservationInfoAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationInfoAccessibilityDA m239get() {
        return newInstance();
    }
}
