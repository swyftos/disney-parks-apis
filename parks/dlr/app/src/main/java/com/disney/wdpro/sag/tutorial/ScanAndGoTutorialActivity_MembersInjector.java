package com.disney.wdpro.sag.tutorial;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity_MembersInjector;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialActivity_MembersInjector implements sk0.b<ScanAndGoTutorialActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<ScanAndGoFeatureToggles> featureTogglesProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoSession> scanAndGoSessionProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ScanAndGoTutorialViewModel>> viewModelFactoryProvider;

    private ScanAndGoTutorialActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ScanAndGoFeatureToggles> jVar13, j<ScanAndGoSession> jVar14, j<IdentityManager> jVar15, j<ProfileEnvironment> jVar16, j<com.disney.wdpro.fnb.commons.k<ScanAndGoTutorialViewModel>> jVar17) {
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
        this.viewModelFactoryProvider = jVar17;
    }

    public static sk0.b<ScanAndGoTutorialActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ScanAndGoFeatureToggles> jVar13, j<ScanAndGoSession> jVar14, j<IdentityManager> jVar15, j<ProfileEnvironment> jVar16, j<com.disney.wdpro.fnb.commons.k<ScanAndGoTutorialViewModel>> jVar17) {
        return new ScanAndGoTutorialActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectViewModelFactory(ScanAndGoTutorialActivity scanAndGoTutorialActivity, com.disney.wdpro.fnb.commons.k<ScanAndGoTutorialViewModel> kVar) {
        scanAndGoTutorialActivity.viewModelFactory = kVar;
    }

    public void injectMembers(ScanAndGoTutorialActivity scanAndGoTutorialActivity) {
        com.disney.wdpro.commons.e.e(scanAndGoTutorialActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(scanAndGoTutorialActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(scanAndGoTutorialActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(scanAndGoTutorialActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(scanAndGoTutorialActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(scanAndGoTutorialActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(scanAndGoTutorialActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(scanAndGoTutorialActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(scanAndGoTutorialActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(scanAndGoTutorialActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(scanAndGoTutorialActivity, (x) this.timeProvider.get());
        g.a(scanAndGoTutorialActivity, (i0) this.navigationBarStrategyProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectFeatureToggles(scanAndGoTutorialActivity, (ScanAndGoFeatureToggles) this.featureTogglesProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectScanAndGoSession(scanAndGoTutorialActivity, (ScanAndGoSession) this.scanAndGoSessionProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectIdentityManager(scanAndGoTutorialActivity, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectProfileEnvironment(scanAndGoTutorialActivity, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        injectViewModelFactory(scanAndGoTutorialActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
