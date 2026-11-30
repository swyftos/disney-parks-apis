package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class GenericDineReservationDA_Factory implements tk0.e<GenericDineReservationDA> {

    private static final class InstanceHolder {
        static final GenericDineReservationDA_Factory INSTANCE = new GenericDineReservationDA_Factory();

        private InstanceHolder() {
        }
    }

    public static GenericDineReservationDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GenericDineReservationDA newInstance() {
        return new GenericDineReservationDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenericDineReservationDA m382get() {
        return newInstance();
    }
}
