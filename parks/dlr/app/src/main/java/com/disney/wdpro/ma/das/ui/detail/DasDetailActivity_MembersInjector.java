package com.disney.wdpro.ma.das.ui.detail;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasDetailActivity_MembersInjector implements b<DasDetailActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private DasDetailActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13) {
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
    }

    public static b<DasDetailActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13) {
        return new DasDetailActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectNavigationIconFactory(DasDetailActivity dasDetailActivity, MANavigationIconFactory mANavigationIconFactory) {
        dasDetailActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public void injectMembers(DasDetailActivity dasDetailActivity) {
        e.e(dasDetailActivity, (StickyEventBus) this.busProvider.get());
        e.d(dasDetailActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(dasDetailActivity, (c.b) this.navigationListenerProvider.get());
        e.b(dasDetailActivity, (k) this.analyticsHelperProvider.get());
        e.f(dasDetailActivity, (o) this.crashHelperProvider.get());
        e.a(dasDetailActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(dasDetailActivity, (f) this.androidInjectorProvider.get());
        e.h(dasDetailActivity, (Optional) this.screenReporterProvider.get());
        e.i(dasDetailActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(dasDetailActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dasDetailActivity, (x) this.timeProvider.get());
        g.a(dasDetailActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationIconFactory(dasDetailActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
    }
}
