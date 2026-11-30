package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import android.content.Context;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetFacilityStoresUseCase_Factory implements e<GetFacilityStoresUseCase> {
    private final j<Context> contextProvider;
    private final j<l> locationMonitorProvider;
    private final j<Float> proximityRangeProvider;
    private final j<ScanAndGoRepository> scanAndGoRepositoryProvider;
    private final j<StoreListUpliftRepository> storeListUpliftRepositoryProvider;

    private GetFacilityStoresUseCase_Factory(j<ScanAndGoRepository> jVar, j<l> jVar2, j<Context> jVar3, j<StoreListUpliftRepository> jVar4, j<Float> jVar5) {
        this.scanAndGoRepositoryProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.contextProvider = jVar3;
        this.storeListUpliftRepositoryProvider = jVar4;
        this.proximityRangeProvider = jVar5;
    }

    public static GetFacilityStoresUseCase_Factory create(j<ScanAndGoRepository> jVar, j<l> jVar2, j<Context> jVar3, j<StoreListUpliftRepository> jVar4, j<Float> jVar5) {
        return new GetFacilityStoresUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GetFacilityStoresUseCase newInstance(ScanAndGoRepository scanAndGoRepository, l lVar, Context context, StoreListUpliftRepository storeListUpliftRepository, float f) {
        return new GetFacilityStoresUseCase(scanAndGoRepository, lVar, context, storeListUpliftRepository, f);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetFacilityStoresUseCase m307get() {
        return newInstance((ScanAndGoRepository) this.scanAndGoRepositoryProvider.get(), (l) this.locationMonitorProvider.get(), (Context) this.contextProvider.get(), (StoreListUpliftRepository) this.storeListUpliftRepositoryProvider.get(), ((Float) this.proximityRangeProvider.get()).floatValue());
    }
}
