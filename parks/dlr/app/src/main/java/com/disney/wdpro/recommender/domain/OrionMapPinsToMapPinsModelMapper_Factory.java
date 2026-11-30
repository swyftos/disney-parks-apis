package com.disney.wdpro.recommender.domain;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class OrionMapPinsToMapPinsModelMapper_Factory implements e<OrionMapPinsToMapPinsModelMapper> {

    private static final class InstanceHolder {
        static final OrionMapPinsToMapPinsModelMapper_Factory INSTANCE = new OrionMapPinsToMapPinsModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionMapPinsToMapPinsModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionMapPinsToMapPinsModelMapper newInstance() {
        return new OrionMapPinsToMapPinsModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionMapPinsToMapPinsModelMapper m259get() {
        return newInstance();
    }
}
