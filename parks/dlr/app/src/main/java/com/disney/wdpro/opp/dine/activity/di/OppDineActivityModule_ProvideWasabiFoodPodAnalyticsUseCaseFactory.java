package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideWasabiFoodPodAnalyticsUseCaseFactory implements e<WasabiFoodPodAnalyticsUseCase> {
    private final j<WasabiFoodPodAnalyticsUseCaseImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideWasabiFoodPodAnalyticsUseCaseFactory(OppDineActivityModule oppDineActivityModule, j<WasabiFoodPodAnalyticsUseCaseImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideWasabiFoodPodAnalyticsUseCaseFactory create(OppDineActivityModule oppDineActivityModule, j<WasabiFoodPodAnalyticsUseCaseImpl> jVar) {
        return new OppDineActivityModule_ProvideWasabiFoodPodAnalyticsUseCaseFactory(oppDineActivityModule, jVar);
    }

    public static WasabiFoodPodAnalyticsUseCase provideWasabiFoodPodAnalyticsUseCase(OppDineActivityModule oppDineActivityModule, WasabiFoodPodAnalyticsUseCaseImpl wasabiFoodPodAnalyticsUseCaseImpl) {
        return (WasabiFoodPodAnalyticsUseCase) i.e(oppDineActivityModule.provideWasabiFoodPodAnalyticsUseCase(wasabiFoodPodAnalyticsUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodAnalyticsUseCase m982get() {
        return provideWasabiFoodPodAnalyticsUseCase(this.module, (WasabiFoodPodAnalyticsUseCaseImpl) this.implProvider.get());
    }
}
