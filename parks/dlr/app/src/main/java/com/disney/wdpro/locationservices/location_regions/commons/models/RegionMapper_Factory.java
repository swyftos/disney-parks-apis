package com.disney.wdpro.locationservices.location_regions.commons.models;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class RegionMapper_Factory implements e<RegionMapper> {

    private static final class InstanceHolder {
        static final RegionMapper_Factory INSTANCE = new RegionMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RegionMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RegionMapper newInstance() {
        return new RegionMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegionMapper m92get() {
        return newInstance();
    }
}
