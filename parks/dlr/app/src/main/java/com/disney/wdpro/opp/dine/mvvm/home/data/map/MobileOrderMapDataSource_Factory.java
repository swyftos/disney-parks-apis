package com.disney.wdpro.opp.dine.mvvm.home.data.map;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMapDataSource_Factory implements e<MobileOrderMapDataSource> {
    private final j<yp.b> dispatcherProvider;
    private final j<FetchHomeLocationsUseCase> fetchHomeLocationsUseCaseProvider;
    private final j<MobileOrderPinMapper> pinMapperProvider;

    private MobileOrderMapDataSource_Factory(j<FetchHomeLocationsUseCase> jVar, j<MobileOrderPinMapper> jVar2, j<yp.b> jVar3) {
        this.fetchHomeLocationsUseCaseProvider = jVar;
        this.pinMapperProvider = jVar2;
        this.dispatcherProvider = jVar3;
    }

    public static MobileOrderMapDataSource_Factory create(j<FetchHomeLocationsUseCase> jVar, j<MobileOrderPinMapper> jVar2, j<yp.b> jVar3) {
        return new MobileOrderMapDataSource_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderMapDataSource newInstance(FetchHomeLocationsUseCase fetchHomeLocationsUseCase, MobileOrderPinMapper mobileOrderPinMapper, yp.b bVar) {
        return new MobileOrderMapDataSource(fetchHomeLocationsUseCase, mobileOrderPinMapper, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMapDataSource m147get() {
        return newInstance((FetchHomeLocationsUseCase) this.fetchHomeLocationsUseCaseProvider.get(), (MobileOrderPinMapper) this.pinMapperProvider.get(), (yp.b) this.dispatcherProvider.get());
    }
}
