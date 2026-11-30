package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsUseCasesFactory implements e<MobileOrderFinderDetailsUseCases> {
    private final j<FetchArrivalWindowsUseCase> fetchArrivalWindowsUseCaseProvider;
    private final j<FreezeArrivalWindowUseCase> freezeArrivalWindowsUseCaseProvider;
    private final j<MobileOrderFinderDetailErrorEventUseCase> mobileOrderFinderDetailErrorEventUseCaseProvider;
    private final j<MobileOrderFinderDetailsAnalyticsUseCase> mobileOrderFinderDetailsAnalyticsUseCasesProvider;
    private final j<MobileOrderFinderDetailsRecordEventUseCase> mobileOrderFinderDetailsRecordEventUseCaseProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsUseCasesFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FetchArrivalWindowsUseCase> jVar, j<FreezeArrivalWindowUseCase> jVar2, j<MobileOrderFinderDetailsAnalyticsUseCase> jVar3, j<MobileOrderFinderDetailErrorEventUseCase> jVar4, j<MobileOrderFinderDetailsRecordEventUseCase> jVar5) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.fetchArrivalWindowsUseCaseProvider = jVar;
        this.freezeArrivalWindowsUseCaseProvider = jVar2;
        this.mobileOrderFinderDetailsAnalyticsUseCasesProvider = jVar3;
        this.mobileOrderFinderDetailErrorEventUseCaseProvider = jVar4;
        this.mobileOrderFinderDetailsRecordEventUseCaseProvider = jVar5;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsUseCasesFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FetchArrivalWindowsUseCase> jVar, j<FreezeArrivalWindowUseCase> jVar2, j<MobileOrderFinderDetailsAnalyticsUseCase> jVar3, j<MobileOrderFinderDetailErrorEventUseCase> jVar4, j<MobileOrderFinderDetailsRecordEventUseCase> jVar5) {
        return new MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsUseCasesFactory(mobileOrderFinderDetailsActivityModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderFinderDetailsUseCases provideMobileOrderFinderDetailsUseCases(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, FetchArrivalWindowsUseCase fetchArrivalWindowsUseCase, FreezeArrivalWindowUseCase freezeArrivalWindowUseCase, MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase, MobileOrderFinderDetailErrorEventUseCase mobileOrderFinderDetailErrorEventUseCase, MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase) {
        return (MobileOrderFinderDetailsUseCases) i.e(mobileOrderFinderDetailsActivityModule.provideMobileOrderFinderDetailsUseCases(fetchArrivalWindowsUseCase, freezeArrivalWindowUseCase, mobileOrderFinderDetailsAnalyticsUseCase, mobileOrderFinderDetailErrorEventUseCase, mobileOrderFinderDetailsRecordEventUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsUseCases m299get() {
        return provideMobileOrderFinderDetailsUseCases(this.module, (FetchArrivalWindowsUseCase) this.fetchArrivalWindowsUseCaseProvider.get(), (FreezeArrivalWindowUseCase) this.freezeArrivalWindowsUseCaseProvider.get(), (MobileOrderFinderDetailsAnalyticsUseCase) this.mobileOrderFinderDetailsAnalyticsUseCasesProvider.get(), (MobileOrderFinderDetailErrorEventUseCase) this.mobileOrderFinderDetailErrorEventUseCaseProvider.get(), (MobileOrderFinderDetailsRecordEventUseCase) this.mobileOrderFinderDetailsRecordEventUseCaseProvider.get());
    }
}
