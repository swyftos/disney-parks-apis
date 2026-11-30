package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public ReservationDateAccessibilityDA m298get() {
        return newInstance();
    }
}
