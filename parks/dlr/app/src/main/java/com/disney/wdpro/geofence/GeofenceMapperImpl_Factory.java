package com.disney.wdpro.geofence;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceMapperImpl_Factory implements e<GeofenceMapperImpl> {

    private static final class InstanceHolder {
        static final GeofenceMapperImpl_Factory INSTANCE = new GeofenceMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static GeofenceMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GeofenceMapperImpl newInstance() {
        return new GeofenceMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceMapperImpl m23get() {
        return newInstance();
    }
}
