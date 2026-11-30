package com.disney.hkdlprofile.webview;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.domain.WebLoginUseCase;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileWebServices_MembersInjector implements bl0.b<HKDLProfileWebServices> {
    private final dl0.j<ko.a> adobeNotificationTrackingHelperProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<ProfileApiService> apiServiceProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<HKDLProfileEnvironment> hkdlProfileEnvironmentProvider;
    private final dl0.j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final dl0.j<i0> navigationBarStrategyProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<ProfileUseCase> profileUseCaseProvider;
    private final dl0.j<v> reachabilityMonitorProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SecretConfig> secretConfigProvider;
    private final dl0.j<x> timeProvider;
    private final dl0.j<WebLoginUseCase> webLoginUseCaseProvider;

    private HKDLProfileWebServices_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<ProfileApiService> jVar13, dl0.j<HKDLProfileEnvironment> jVar14, dl0.j<ProfileUseCase> jVar15, dl0.j<WebLoginUseCase> jVar16, dl0.j<HKDLCommonResourceManager> jVar17, dl0.j<LightBoxSessionManager> jVar18, dl0.j<v> jVar19) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.apiServiceProvider = jVar13;
        this.hkdlProfileEnvironmentProvider = jVar14;
        this.profileUseCaseProvider = jVar15;
        this.webLoginUseCaseProvider = jVar16;
        this.commonResourceManagerProvider = jVar17;
        this.lightBoxSessionManagerProvider = jVar18;
        this.reachabilityMonitorProvider = jVar19;
    }

    public static bl0.b<HKDLProfileWebServices> create(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<ProfileApiService> jVar13, dl0.j<HKDLProfileEnvironment> jVar14, dl0.j<ProfileUseCase> jVar15, dl0.j<WebLoginUseCase> jVar16, dl0.j<HKDLCommonResourceManager> jVar17, dl0.j<LightBoxSessionManager> jVar18, dl0.j<v> jVar19) {
        return new HKDLProfileWebServices_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectApiService(HKDLProfileWebServices hKDLProfileWebServices, ProfileApiService profileApiService) {
        hKDLProfileWebServices.apiService = profileApiService;
    }

    public static void injectCommonResourceManager(HKDLProfileWebServices hKDLProfileWebServices, HKDLCommonResourceManager hKDLCommonResourceManager) {
        hKDLProfileWebServices.commonResourceManager = hKDLCommonResourceManager;
    }

    public static void injectHkdlProfileEnvironment(HKDLProfileWebServices hKDLProfileWebServices, HKDLProfileEnvironment hKDLProfileEnvironment) {
        hKDLProfileWebServices.hkdlProfileEnvironment = hKDLProfileEnvironment;
    }

    public static void injectLightBoxSessionManager(HKDLProfileWebServices hKDLProfileWebServices, LightBoxSessionManager lightBoxSessionManager) {
        hKDLProfileWebServices.lightBoxSessionManager = lightBoxSessionManager;
    }

    public static void injectProfileUseCase(HKDLProfileWebServices hKDLProfileWebServices, ProfileUseCase profileUseCase) {
        hKDLProfileWebServices.profileUseCase = profileUseCase;
    }

    public static void injectReachabilityMonitor(HKDLProfileWebServices hKDLProfileWebServices, v vVar) {
        hKDLProfileWebServices.reachabilityMonitor = vVar;
    }

    public static void injectWebLoginUseCase(HKDLProfileWebServices hKDLProfileWebServices, WebLoginUseCase webLoginUseCase) {
        hKDLProfileWebServices.webLoginUseCase = webLoginUseCase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(HKDLProfileWebServices hKDLProfileWebServices) {
        com.disney.wdpro.commons.e.e(hKDLProfileWebServices, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(hKDLProfileWebServices, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(hKDLProfileWebServices, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(hKDLProfileWebServices, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(hKDLProfileWebServices, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(hKDLProfileWebServices, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(hKDLProfileWebServices, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(hKDLProfileWebServices, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(hKDLProfileWebServices, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(hKDLProfileWebServices, (SecretConfig) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(hKDLProfileWebServices, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(hKDLProfileWebServices, (i0) this.navigationBarStrategyProvider.get());
        injectApiService(hKDLProfileWebServices, (ProfileApiService) this.apiServiceProvider.get());
        injectHkdlProfileEnvironment(hKDLProfileWebServices, (HKDLProfileEnvironment) this.hkdlProfileEnvironmentProvider.get());
        injectProfileUseCase(hKDLProfileWebServices, (ProfileUseCase) this.profileUseCaseProvider.get());
        injectWebLoginUseCase(hKDLProfileWebServices, (WebLoginUseCase) this.webLoginUseCaseProvider.get());
        injectCommonResourceManager(hKDLProfileWebServices, (HKDLCommonResourceManager) this.commonResourceManagerProvider.get());
        injectLightBoxSessionManager(hKDLProfileWebServices, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
        injectReachabilityMonitor(hKDLProfileWebServices, (v) this.reachabilityMonitorProvider.get());
    }
}
