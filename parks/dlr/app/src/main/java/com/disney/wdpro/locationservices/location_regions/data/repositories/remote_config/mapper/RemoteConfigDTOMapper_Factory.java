package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class RemoteConfigDTOMapper_Factory implements e<RemoteConfigDTOMapper> {

    private static final class InstanceHolder {
        static final RemoteConfigDTOMapper_Factory INSTANCE = new RemoteConfigDTOMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RemoteConfigDTOMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RemoteConfigDTOMapper newInstance() {
        return new RemoteConfigDTOMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigDTOMapper m101get() {
        return newInstance();
    }
}
