package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.SourceMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvidesSourceMapperFactory implements e<SourceMapper> {
    private final LocationRegionsRepositoryModule module;

    private LocationRegionsRepositoryModule_ProvidesSourceMapperFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        this.module = locationRegionsRepositoryModule;
    }

    public static LocationRegionsRepositoryModule_ProvidesSourceMapperFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return new LocationRegionsRepositoryModule_ProvidesSourceMapperFactory(locationRegionsRepositoryModule);
    }

    public static SourceMapper providesSourceMapper(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return (SourceMapper) i.e(locationRegionsRepositoryModule.providesSourceMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SourceMapper m418get() {
        return providesSourceMapper(this.module);
    }
}
