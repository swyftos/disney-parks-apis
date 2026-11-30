package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.use_cases.DLROnBoardingServiceCallUseCaseImpl;
import com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase;
import com.disney.wdpro.recommender.core.manager.use_cases.WDWOnBoardingServiceCallUseCaseImpl;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvidesOnboardingServiceCallUseCase$recommender_lib_releaseFactory implements jm0.e<OnBoardingServiceCallUseCase> {
    private final jm0.j<DLROnBoardingServiceCallUseCaseImpl> dlrUseCaseImplProvider;
    private final RecommenderModule module;
    private final jm0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<WDWOnBoardingServiceCallUseCaseImpl> wdwUseCaseImplProvider;

    private RecommenderModule_ProvidesOnboardingServiceCallUseCase$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<ProxyFactory> jVar, jm0.j<MAParkAppConfiguration> jVar2, jm0.j<WDWOnBoardingServiceCallUseCaseImpl> jVar3, jm0.j<DLROnBoardingServiceCallUseCaseImpl> jVar4) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.wdwUseCaseImplProvider = jVar3;
        this.dlrUseCaseImplProvider = jVar4;
    }

    public static RecommenderModule_ProvidesOnboardingServiceCallUseCase$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<ProxyFactory> jVar, jm0.j<MAParkAppConfiguration> jVar2, jm0.j<WDWOnBoardingServiceCallUseCaseImpl> jVar3, jm0.j<DLROnBoardingServiceCallUseCaseImpl> jVar4) {
        return new RecommenderModule_ProvidesOnboardingServiceCallUseCase$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OnBoardingServiceCallUseCase providesOnboardingServiceCallUseCase$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, MAParkAppConfiguration mAParkAppConfiguration, WDWOnBoardingServiceCallUseCaseImpl wDWOnBoardingServiceCallUseCaseImpl, DLROnBoardingServiceCallUseCaseImpl dLROnBoardingServiceCallUseCaseImpl) {
        return (OnBoardingServiceCallUseCase) jm0.i.e(recommenderModule.providesOnboardingServiceCallUseCase$recommender_lib_release(proxyFactory, mAParkAppConfiguration, wDWOnBoardingServiceCallUseCaseImpl, dLROnBoardingServiceCallUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardingServiceCallUseCase m104get() {
        return providesOnboardingServiceCallUseCase$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (WDWOnBoardingServiceCallUseCaseImpl) this.wdwUseCaseImplProvider.get(), (DLROnBoardingServiceCallUseCaseImpl) this.dlrUseCaseImplProvider.get());
    }
}
