package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource.GetAvailableRegionsUseCase;
import dl0.e;
import dl0.j;
import kotlin.Unit;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AvailableRegionsManagerImpl_Factory implements e<AvailableRegionsManagerImpl> {
    private final j<DataAccess<AvailableRegionsData, Unit>> dataAccessProvider;
    private final j<DateTimeHelper> dateTimeHelperProvider;
    private final j<GetAvailableRegionsUseCase> getAvailableRegionsUseCaseProvider;
    private final j<AvailableRegionsDataMapper> mapperProvider;

    private AvailableRegionsManagerImpl_Factory(j<DateTimeHelper> jVar, j<GetAvailableRegionsUseCase> jVar2, j<DataAccess<AvailableRegionsData, Unit>> jVar3, j<AvailableRegionsDataMapper> jVar4) {
        this.dateTimeHelperProvider = jVar;
        this.getAvailableRegionsUseCaseProvider = jVar2;
        this.dataAccessProvider = jVar3;
        this.mapperProvider = jVar4;
    }

    public static AvailableRegionsManagerImpl_Factory create(j<DateTimeHelper> jVar, j<GetAvailableRegionsUseCase> jVar2, j<DataAccess<AvailableRegionsData, Unit>> jVar3, j<AvailableRegionsDataMapper> jVar4) {
        return new AvailableRegionsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static AvailableRegionsManagerImpl newInstance(DateTimeHelper dateTimeHelper, GetAvailableRegionsUseCase getAvailableRegionsUseCase, DataAccess<AvailableRegionsData, Unit> dataAccess, AvailableRegionsDataMapper availableRegionsDataMapper) {
        return new AvailableRegionsManagerImpl(dateTimeHelper, getAvailableRegionsUseCase, dataAccess, availableRegionsDataMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsManagerImpl m373get() {
        return newInstance((DateTimeHelper) this.dateTimeHelperProvider.get(), (GetAvailableRegionsUseCase) this.getAvailableRegionsUseCaseProvider.get(), (DataAccess) this.dataAccessProvider.get(), (AvailableRegionsDataMapper) this.mapperProvider.get());
    }
}
