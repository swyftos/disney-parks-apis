package com.disney.wdpro.transportation.car_finder_ui.domain.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ParkListModelMapper_Factory implements e<ParkListModelMapper> {

    private static final class InstanceHolder {
        static final ParkListModelMapper_Factory INSTANCE = new ParkListModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static ParkListModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParkListModelMapper newInstance() {
        return new ParkListModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkListModelMapper m85get() {
        return newInstance();
    }
}
