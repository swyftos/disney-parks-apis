package com.disney.hkdlar.activities;

import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;
import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARUnityActivity_MembersInjector implements bl0.b<HKDLARUnityActivity> {
    private final dl0.j<ko.a> adobeNotificationTrackingHelperProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<qm.j> analyticsHelperProvider2;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<HKDLAREnvironment> environmentProvider;
    private final dl0.j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;
    private final dl0.j<HKDLARHttpAPI> hkdlarHttpAPIProvider;
    private final dl0.j<l> locationMonitorProvider;
    private final dl0.j<o80.b> mapFeatureToggleProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<HKDLRetrofitManager> retrofitManagerProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SecretConfig> secretConfigProvider;

    private HKDLARUnityActivity_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<qm.j> jVar11, dl0.j<HKDLAREnvironment> jVar12, dl0.j<l> jVar13, dl0.j<HKDLARHttpAPI> jVar14, dl0.j<HKDLRetrofitManager> jVar15, dl0.j<o80.b> jVar16, dl0.j<HKDLProfileConfiguration> jVar17) {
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
        this.analyticsHelperProvider2 = jVar11;
        this.environmentProvider = jVar12;
        this.locationMonitorProvider = jVar13;
        this.hkdlarHttpAPIProvider = jVar14;
        this.retrofitManagerProvider = jVar15;
        this.mapFeatureToggleProvider = jVar16;
        this.hkdlProfileConfigurationProvider = jVar17;
    }

    public static bl0.b<HKDLARUnityActivity> create(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<qm.j> jVar11, dl0.j<HKDLAREnvironment> jVar12, dl0.j<l> jVar13, dl0.j<HKDLARHttpAPI> jVar14, dl0.j<HKDLRetrofitManager> jVar15, dl0.j<o80.b> jVar16, dl0.j<HKDLProfileConfiguration> jVar17) {
        return new HKDLARUnityActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAnalyticsHelper(HKDLARUnityActivity hKDLARUnityActivity, qm.j jVar) {
        hKDLARUnityActivity.analyticsHelper = jVar;
    }

    public static void injectEnvironment(HKDLARUnityActivity hKDLARUnityActivity, HKDLAREnvironment hKDLAREnvironment) {
        hKDLARUnityActivity.environment = hKDLAREnvironment;
    }

    public static void injectHkdlProfileConfiguration(HKDLARUnityActivity hKDLARUnityActivity, HKDLProfileConfiguration hKDLProfileConfiguration) {
        hKDLARUnityActivity.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public static void injectHkdlarHttpAPI(HKDLARUnityActivity hKDLARUnityActivity, HKDLARHttpAPI hKDLARHttpAPI) {
        hKDLARUnityActivity.hkdlarHttpAPI = hKDLARHttpAPI;
    }

    public static void injectLocationMonitor(HKDLARUnityActivity hKDLARUnityActivity, l lVar) {
        hKDLARUnityActivity.locationMonitor = lVar;
    }

    public static void injectMapFeatureToggle(HKDLARUnityActivity hKDLARUnityActivity, o80.b bVar) {
        hKDLARUnityActivity.mapFeatureToggle = bVar;
    }

    public static void injectRetrofitManager(HKDLARUnityActivity hKDLARUnityActivity, HKDLRetrofitManager hKDLRetrofitManager) {
        hKDLARUnityActivity.retrofitManager = hKDLRetrofitManager;
    }

    public void injectMembers(HKDLARUnityActivity hKDLARUnityActivity) {
        com.disney.wdpro.commons.e.e(hKDLARUnityActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(hKDLARUnityActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(hKDLARUnityActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(hKDLARUnityActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(hKDLARUnityActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(hKDLARUnityActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(hKDLARUnityActivity, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(hKDLARUnityActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(hKDLARUnityActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(hKDLARUnityActivity, (SecretConfig) this.secretConfigProvider.get());
        injectAnalyticsHelper(hKDLARUnityActivity, (qm.j) this.analyticsHelperProvider2.get());
        injectEnvironment(hKDLARUnityActivity, (HKDLAREnvironment) this.environmentProvider.get());
        injectLocationMonitor(hKDLARUnityActivity, (l) this.locationMonitorProvider.get());
        injectHkdlarHttpAPI(hKDLARUnityActivity, (HKDLARHttpAPI) this.hkdlarHttpAPIProvider.get());
        injectRetrofitManager(hKDLARUnityActivity, (HKDLRetrofitManager) this.retrofitManagerProvider.get());
        injectMapFeatureToggle(hKDLARUnityActivity, (o80.b) this.mapFeatureToggleProvider.get());
        injectHkdlProfileConfiguration(hKDLARUnityActivity, (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
