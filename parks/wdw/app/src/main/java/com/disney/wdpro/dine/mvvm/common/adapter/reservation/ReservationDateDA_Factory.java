package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDateDA_Factory implements e<ReservationDateDA> {

    private static final class InstanceHolder {
        static final ReservationDateDA_Factory INSTANCE = new ReservationDateDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationDateDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationDateDA newInstance() {
        return new ReservationDateDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDateDA m300get() {
        return newInstance();
    }
}
