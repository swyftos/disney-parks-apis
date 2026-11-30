package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.LocationServicesStateUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.LocationServicesStateUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeActivityModule_ProvideLocationServicesUseCaseFactory implements e<LocationServicesStateUseCase> {
    private final j<LocationServicesStateUseCaseImpl> implProvider;
    private final MobileOrderHomeActivityModule module;

    private MobileOrderHomeActivityModule_ProvideLocationServicesUseCaseFactory(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<LocationServicesStateUseCaseImpl> jVar) {
        this.module = mobileOrderHomeActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderHomeActivityModule_ProvideLocationServicesUseCaseFactory create(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<LocationServicesStateUseCaseImpl> jVar) {
        return new MobileOrderHomeActivityModule_ProvideLocationServicesUseCaseFactory(mobileOrderHomeActivityModule, jVar);
    }

    public static LocationServicesStateUseCase provideLocationServicesUseCase(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, LocationServicesStateUseCaseImpl locationServicesStateUseCaseImpl) {
        return (LocationServicesStateUseCase) i.e(mobileOrderHomeActivityModule.provideLocationServicesUseCase(locationServicesStateUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesStateUseCase m165get() {
        return provideLocationServicesUseCase(this.module, (LocationServicesStateUseCaseImpl) this.implProvider.get());
    }
}
