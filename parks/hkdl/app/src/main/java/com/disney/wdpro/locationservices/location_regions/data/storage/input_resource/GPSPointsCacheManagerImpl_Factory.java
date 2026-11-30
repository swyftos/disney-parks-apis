package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class GPSPointsCacheManagerImpl_Factory implements e<GPSPointsCacheManagerImpl> {
    private final j<DataAccess<GuestLocationsData, GPSPointsQuery>> dataAccessProvider;
    private final j<DateTimeHelper> dateTimeHelperProvider;
    private final j<GPSPointsDataMapper> mapperProvider;

    private GPSPointsCacheManagerImpl_Factory(j<DateTimeHelper> jVar, j<DataAccess<GuestLocationsData, GPSPointsQuery>> jVar2, j<GPSPointsDataMapper> jVar3) {
        this.dateTimeHelperProvider = jVar;
        this.dataAccessProvider = jVar2;
        this.mapperProvider = jVar3;
    }

    public static GPSPointsCacheManagerImpl_Factory create(j<DateTimeHelper> jVar, j<DataAccess<GuestLocationsData, GPSPointsQuery>> jVar2, j<GPSPointsDataMapper> jVar3) {
        return new GPSPointsCacheManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GPSPointsCacheManagerImpl newInstance(DateTimeHelper dateTimeHelper, DataAccess<GuestLocationsData, GPSPointsQuery> dataAccess, GPSPointsDataMapper gPSPointsDataMapper) {
        return new GPSPointsCacheManagerImpl(dateTimeHelper, dataAccess, gPSPointsDataMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPSPointsCacheManagerImpl m371get() {
        return newInstance((DateTimeHelper) this.dateTimeHelperProvider.get(), (DataAccess) this.dataAccessProvider.get(), (GPSPointsDataMapper) this.mapperProvider.get());
    }
}
