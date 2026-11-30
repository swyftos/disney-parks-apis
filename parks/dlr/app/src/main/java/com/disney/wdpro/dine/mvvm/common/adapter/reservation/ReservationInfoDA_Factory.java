package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationInfoDA_Factory implements e<ReservationInfoDA> {

    private static final class InstanceHolder {
        static final ReservationInfoDA_Factory INSTANCE = new ReservationInfoDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationInfoDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationInfoDA newInstance() {
        return new ReservationInfoDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationInfoDA m240get() {
        return newInstance();
    }
}
