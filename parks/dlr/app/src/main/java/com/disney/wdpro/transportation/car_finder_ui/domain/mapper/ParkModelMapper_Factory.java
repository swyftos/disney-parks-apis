package com.disney.wdpro.transportation.car_finder_ui.domain.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ParkModelMapper_Factory implements e<ParkModelMapper> {

    private static final class InstanceHolder {
        static final ParkModelMapper_Factory INSTANCE = new ParkModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static ParkModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParkModelMapper newInstance() {
        return new ParkModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkModelMapper m86get() {
        return newInstance();
    }
}
