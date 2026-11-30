package com.disney.wdpro.sag;

import cm.a;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity_MembersInjector;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoActivity_MembersInjector implements b<ScanAndGoActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<ScanAndGoFeatureToggles> featureTogglesProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoCrashHelper> scanAndGoCrashHelperProvider;
    private final j<ScanAndGoSession> scanAndGoSessionProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ScanAndGoActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ScanAndGoFeatureToggles> jVar13, j<ScanAndGoSession> jVar14, j<IdentityManager> jVar15, j<ProfileEnvironment> jVar16, j<ScanAndGoCrashHelper> jVar17) {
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
        this.scanAndGoCrashHelperProvider = jVar17;
    }

    public static b<ScanAndGoActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ScanAndGoFeatureToggles> jVar13, j<ScanAndGoSession> jVar14, j<IdentityManager> jVar15, j<ProfileEnvironment> jVar16, j<ScanAndGoCrashHelper> jVar17) {
        return new ScanAndGoActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectScanAndGoCrashHelper(ScanAndGoActivity scanAndGoActivity, ScanAndGoCrashHelper scanAndGoCrashHelper) {
        scanAndGoActivity.scanAndGoCrashHelper = scanAndGoCrashHelper;
    }

    public void injectMembers(ScanAndGoActivity scanAndGoActivity) {
        e.e(scanAndGoActivity, (StickyEventBus) this.busProvider.get());
        e.d(scanAndGoActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(scanAndGoActivity, (c.b) this.navigationListenerProvider.get());
        e.b(scanAndGoActivity, (k) this.analyticsHelperProvider.get());
        e.f(scanAndGoActivity, (o) this.crashHelperProvider.get());
        e.a(scanAndGoActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(scanAndGoActivity, (f) this.androidInjectorProvider.get());
        e.h(scanAndGoActivity, (Optional) this.screenReporterProvider.get());
        e.i(scanAndGoActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(scanAndGoActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(scanAndGoActivity, (x) this.timeProvider.get());
        g.a(scanAndGoActivity, (i0) this.navigationBarStrategyProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectFeatureToggles(scanAndGoActivity, (ScanAndGoFeatureToggles) this.featureTogglesProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectScanAndGoSession(scanAndGoActivity, (ScanAndGoSession) this.scanAndGoSessionProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectIdentityManager(scanAndGoActivity, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseActivity_MembersInjector.injectProfileEnvironment(scanAndGoActivity, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        injectScanAndGoCrashHelper(scanAndGoActivity, (ScanAndGoCrashHelper) this.scanAndGoCrashHelperProvider.get());
    }
}
