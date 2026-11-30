package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList;
import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkListImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionOnboardingParkListFactory implements tk0.e<OrionOnboardingParkList> {
    private final OrionUiModule module;
    private final tk0.j<OrionOnboardingParkListImpl> onboardingImplProvider;

    private OrionUiModule_ProvideOrionOnboardingParkListFactory(OrionUiModule orionUiModule, tk0.j<OrionOnboardingParkListImpl> jVar) {
        this.module = orionUiModule;
        this.onboardingImplProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionOnboardingParkListFactory create(OrionUiModule orionUiModule, tk0.j<OrionOnboardingParkListImpl> jVar) {
        return new OrionUiModule_ProvideOrionOnboardingParkListFactory(orionUiModule, jVar);
    }

    public static OrionOnboardingParkList provideOrionOnboardingParkList(OrionUiModule orionUiModule, OrionOnboardingParkListImpl orionOnboardingParkListImpl) {
        return (OrionOnboardingParkList) tk0.i.e(orionUiModule.provideOrionOnboardingParkList(orionOnboardingParkListImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOnboardingParkList m213get() {
        return provideOrionOnboardingParkList(this.module, (OrionOnboardingParkListImpl) this.onboardingImplProvider.get());
    }
}
