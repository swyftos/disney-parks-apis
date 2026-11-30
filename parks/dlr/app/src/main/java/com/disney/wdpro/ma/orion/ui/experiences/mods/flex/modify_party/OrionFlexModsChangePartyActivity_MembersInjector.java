package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import cm.a;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyActivity_MembersInjector implements b<OrionFlexModsChangePartyActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private OrionFlexModsChangePartyActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<OrionGlobalCtaAnalyticsHelper> jVar13) {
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
        this.globalCtaAnalyticsHelperProvider = jVar13;
    }

    public static b<OrionFlexModsChangePartyActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<OrionGlobalCtaAnalyticsHelper> jVar13) {
        return new OrionFlexModsChangePartyActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionFlexModsChangePartyActivity orionFlexModsChangePartyActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionFlexModsChangePartyActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public void injectMembers(OrionFlexModsChangePartyActivity orionFlexModsChangePartyActivity) {
        e.e(orionFlexModsChangePartyActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionFlexModsChangePartyActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(orionFlexModsChangePartyActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionFlexModsChangePartyActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionFlexModsChangePartyActivity, (o) this.crashHelperProvider.get());
        e.a(orionFlexModsChangePartyActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionFlexModsChangePartyActivity, (f) this.androidInjectorProvider.get());
        e.h(orionFlexModsChangePartyActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionFlexModsChangePartyActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionFlexModsChangePartyActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionFlexModsChangePartyActivity, (x) this.timeProvider.get());
        g.a(orionFlexModsChangePartyActivity, (i0) this.navigationBarStrategyProvider.get());
        injectGlobalCtaAnalyticsHelper(orionFlexModsChangePartyActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
