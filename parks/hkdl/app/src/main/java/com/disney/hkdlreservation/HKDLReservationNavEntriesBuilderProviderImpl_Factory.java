package com.disney.hkdlreservation;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLReservationNavEntriesBuilderProviderImpl_Factory implements e<HKDLReservationNavEntriesBuilderProviderImpl> {

    private static final class InstanceHolder {
        static final HKDLReservationNavEntriesBuilderProviderImpl_Factory INSTANCE = new HKDLReservationNavEntriesBuilderProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HKDLReservationNavEntriesBuilderProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HKDLReservationNavEntriesBuilderProviderImpl newInstance() {
        return new HKDLReservationNavEntriesBuilderProviderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLReservationNavEntriesBuilderProviderImpl m65get() {
        return newInstance();
    }
}
