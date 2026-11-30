package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationContactElementViewBinder_Factory implements e<ReservationContactElementViewBinder> {

    private static final class InstanceHolder {
        static final ReservationContactElementViewBinder_Factory INSTANCE = new ReservationContactElementViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationContactElementViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationContactElementViewBinder newInstance() {
        return new ReservationContactElementViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationContactElementViewBinder m247get() {
        return newInstance();
    }
}
