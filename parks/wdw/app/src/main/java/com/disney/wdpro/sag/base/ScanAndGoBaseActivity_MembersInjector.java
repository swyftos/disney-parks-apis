package com.disney.wdpro.sag.base;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoBaseActivity_MembersInjector implements im0.b<ScanAndGoBaseActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<ScanAndGoFeatureToggles> featureTogglesProvider;
    private final jm0.j<IdentityManager> identityManagerProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final jm0.j<ScanAndGoSession> scanAndGoSessionProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;

    private ScanAndGoBaseActivity_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<ScanAndGoFeatureToggles> jVar13, jm0.j<ScanAndGoSession> jVar14, jm0.j<IdentityManager> jVar15, jm0.j<ProfileEnvironment> jVar16) {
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
        this.featureTogglesProvider = jVar13;
        this.scanAndGoSessionProvider = jVar14;
        this.identityManagerProvider = jVar15;
        this.profileEnvironmentProvider = jVar16;
    }

    public static im0.b<ScanAndGoBaseActivity> create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<ScanAndGoFeatureToggles> jVar13, jm0.j<ScanAndGoSession> jVar14, jm0.j<IdentityManager> jVar15, jm0.j<ProfileEnvironment> jVar16) {
        return new ScanAndGoBaseActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectFeatureToggles(ScanAndGoBaseActivity scanAndGoBaseActivity, ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        scanAndGoBaseActivity.featureToggles = scanAndGoFeatureToggles;
    }

    public static void injectIdentityManager(ScanAndGoBaseActivity scanAndGoBaseActivity, IdentityManager identityManager) {
        scanAndGoBaseActivity.identityManager = identityManager;
    }

    public static void injectProfileEnvironment(ScanAndGoBaseActivity scanAndGoBaseActivity, ProfileEnvironment profileEnvironment) {
        scanAndGoBaseActivity.profileEnvironment = profileEnvironment;
    }

    public static void injectScanAndGoSession(ScanAndGoBaseActivity scanAndGoBaseActivity, ScanAndGoSession scanAndGoSession) {
        scanAndGoBaseActivity.scanAndGoSession = scanAndGoSession;
    }

    public void injectMembers(ScanAndGoBaseActivity scanAndGoBaseActivity) {
        com.disney.wdpro.commons.e.e(scanAndGoBaseActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(scanAndGoBaseActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(scanAndGoBaseActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(scanAndGoBaseActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(scanAndGoBaseActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(scanAndGoBaseActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(scanAndGoBaseActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(scanAndGoBaseActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(scanAndGoBaseActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(scanAndGoBaseActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(scanAndGoBaseActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(scanAndGoBaseActivity, (i0) this.navigationBarStrategyProvider.get());
        injectFeatureToggles(scanAndGoBaseActivity, (ScanAndGoFeatureToggles) this.featureTogglesProvider.get());
        injectScanAndGoSession(scanAndGoBaseActivity, (ScanAndGoSession) this.scanAndGoSessionProvider.get());
        injectIdentityManager(scanAndGoBaseActivity, (IdentityManager) this.identityManagerProvider.get());
        injectProfileEnvironment(scanAndGoBaseActivity, (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
