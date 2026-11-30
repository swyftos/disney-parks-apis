package com.disney.wdpro.opp.dine.mvvm.home.data.map;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCase;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderMapDataSource_Factory implements e<MobileOrderMapDataSource> {
    private final j<oq.b> dispatcherProvider;
    private final j<FetchHomeLocationsUseCase> fetchHomeLocationsUseCaseProvider;
    private final j<MobileOrderPinMapper> pinMapperProvider;

    private MobileOrderMapDataSource_Factory(j<FetchHomeLocationsUseCase> jVar, j<MobileOrderPinMapper> jVar2, j<oq.b> jVar3) {
        this.fetchHomeLocationsUseCaseProvider = jVar;
        this.pinMapperProvider = jVar2;
        this.dispatcherProvider = jVar3;
    }

    public static MobileOrderMapDataSource_Factory create(j<FetchHomeLocationsUseCase> jVar, j<MobileOrderPinMapper> jVar2, j<oq.b> jVar3) {
        return new MobileOrderMapDataSource_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderMapDataSource newInstance(FetchHomeLocationsUseCase fetchHomeLocationsUseCase, MobileOrderPinMapper mobileOrderPinMapper, oq.b bVar) {
        return new MobileOrderMapDataSource(fetchHomeLocationsUseCase, mobileOrderPinMapper, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMapDataSource m147get() {
        return newInstance((FetchHomeLocationsUseCase) this.fetchHomeLocationsUseCaseProvider.get(), (MobileOrderPinMapper) this.pinMapperProvider.get(), (oq.b) this.dispatcherProvider.get());
    }
}
