package com.disney.wdpro.ma.orion.ui.party.cancel;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionCancelPartyActivity_MembersInjector implements b<OrionCancelPartyActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private OrionCancelPartyActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<OrionGlobalCtaAnalyticsHelper> jVar14) {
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
        this.navigationIconFactoryProvider = jVar13;
        this.globalCtaAnalyticsHelperProvider = jVar14;
    }

    public static b<OrionCancelPartyActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<OrionGlobalCtaAnalyticsHelper> jVar14) {
        return new OrionCancelPartyActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionCancelPartyActivity orionCancelPartyActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionCancelPartyActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectNavigationIconFactory(OrionCancelPartyActivity orionCancelPartyActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionCancelPartyActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public void injectMembers(OrionCancelPartyActivity orionCancelPartyActivity) {
        e.e(orionCancelPartyActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionCancelPartyActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionCancelPartyActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionCancelPartyActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionCancelPartyActivity, (o) this.crashHelperProvider.get());
        e.a(orionCancelPartyActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionCancelPartyActivity, (f) this.androidInjectorProvider.get());
        e.h(orionCancelPartyActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionCancelPartyActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionCancelPartyActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionCancelPartyActivity, (x) this.timeProvider.get());
        g.a(orionCancelPartyActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationIconFactory(orionCancelPartyActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectGlobalCtaAnalyticsHelper(orionCancelPartyActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
