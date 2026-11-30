package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationPartyAccessibilityDA_Factory implements tk0.e<ReservationPartyAccessibilityDA> {

    private static final class InstanceHolder {
        static final ReservationPartyAccessibilityDA_Factory INSTANCE = new ReservationPartyAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationPartyAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationPartyAccessibilityDA newInstance() {
        return new ReservationPartyAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationPartyAccessibilityDA m391get() {
        return newInstance();
    }
}
