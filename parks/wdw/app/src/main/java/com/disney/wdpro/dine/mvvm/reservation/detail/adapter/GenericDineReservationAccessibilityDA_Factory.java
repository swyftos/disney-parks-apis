package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

/* JADX INFO: loaded from: classes33.dex */
public final class GenericDineReservationAccessibilityDA_Factory implements jm0.e<GenericDineReservationAccessibilityDA> {

    private static final class InstanceHolder {
        static final GenericDineReservationAccessibilityDA_Factory INSTANCE = new GenericDineReservationAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static GenericDineReservationAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GenericDineReservationAccessibilityDA newInstance() {
        return new GenericDineReservationAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenericDineReservationAccessibilityDA m451get() {
        return newInstance();
    }
}
