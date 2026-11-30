package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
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
