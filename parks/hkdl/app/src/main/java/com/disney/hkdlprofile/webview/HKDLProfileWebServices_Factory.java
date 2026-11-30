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
public final class HKDLProfileWebServices_Factory implements dl0.e<HKDLProfileWebServices> {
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

    private HKDLProfileWebServices_Factory(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<ProfileApiService> jVar13, dl0.j<HKDLProfileEnvironment> jVar14, dl0.j<ProfileUseCase> jVar15, dl0.j<WebLoginUseCase> jVar16, dl0.j<HKDLCommonResourceManager> jVar17, dl0.j<LightBoxSessionManager> jVar18, dl0.j<v> jVar19) {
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

    public static HKDLProfileWebServices_Factory create(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<ProfileApiService> jVar13, dl0.j<HKDLProfileEnvironment> jVar14, dl0.j<ProfileUseCase> jVar15, dl0.j<WebLoginUseCase> jVar16, dl0.j<HKDLCommonResourceManager> jVar17, dl0.j<LightBoxSessionManager> jVar18, dl0.j<v> jVar19) {
        return new HKDLProfileWebServices_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static HKDLProfileWebServices newInstance() {
        return new HKDLProfileWebServices();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.hkdlprofile.webview.HKDLProfileWebServices, com.disney.wdpro.commons.d, com.disney.wdpro.support.activities.d] */
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileWebServices m64get() {
        ?? NewInstance = newInstance();
        com.disney.wdpro.commons.e.e(NewInstance, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(NewInstance, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(NewInstance, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(NewInstance, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(NewInstance, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(NewInstance, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(NewInstance, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(NewInstance, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(NewInstance, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(NewInstance, (SecretConfig) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b((com.disney.wdpro.support.activities.d) NewInstance, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a((com.disney.wdpro.support.activities.d) NewInstance, (i0) this.navigationBarStrategyProvider.get());
        HKDLProfileWebServices_MembersInjector.injectApiService(NewInstance, (ProfileApiService) this.apiServiceProvider.get());
        HKDLProfileWebServices_MembersInjector.injectHkdlProfileEnvironment(NewInstance, (HKDLProfileEnvironment) this.hkdlProfileEnvironmentProvider.get());
        HKDLProfileWebServices_MembersInjector.injectProfileUseCase(NewInstance, (ProfileUseCase) this.profileUseCaseProvider.get());
        HKDLProfileWebServices_MembersInjector.injectWebLoginUseCase(NewInstance, (WebLoginUseCase) this.webLoginUseCaseProvider.get());
        HKDLProfileWebServices_MembersInjector.injectCommonResourceManager(NewInstance, (HKDLCommonResourceManager) this.commonResourceManagerProvider.get());
        HKDLProfileWebServices_MembersInjector.injectLightBoxSessionManager(NewInstance, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
        HKDLProfileWebServices_MembersInjector.injectReachabilityMonitor(NewInstance, (v) this.reachabilityMonitorProvider.get());
        return NewInstance;
    }
}
