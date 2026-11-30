package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDateAccessibilityDA_Factory implements e<ReservationDateAccessibilityDA> {

    private static final class InstanceHolder {
        static final ReservationDateAccessibilityDA_Factory INSTANCE = new ReservationDateAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationDateAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationDateAccessibilityDA newInstance() {
        return new ReservationDateAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDateAccessibilityDA m237get() {
        return newInstance();
    }
}
