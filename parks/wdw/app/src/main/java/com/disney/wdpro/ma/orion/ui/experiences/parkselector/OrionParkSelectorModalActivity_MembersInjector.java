package com.disney.wdpro.ma.orion.ui.experiences.parkselector;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionParkSelectorModalActivity_MembersInjector implements b<OrionParkSelectorModalActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private OrionParkSelectorModalActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<OrionGlobalCtaAnalyticsHelper> jVar11) {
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
        this.globalCtaAnalyticsHelperProvider = jVar11;
    }

    public static b<OrionParkSelectorModalActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<OrionGlobalCtaAnalyticsHelper> jVar11) {
        return new OrionParkSelectorModalActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionParkSelectorModalActivity orionParkSelectorModalActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionParkSelectorModalActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public void injectMembers(OrionParkSelectorModalActivity orionParkSelectorModalActivity) {
        e.e(orionParkSelectorModalActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionParkSelectorModalActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionParkSelectorModalActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionParkSelectorModalActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionParkSelectorModalActivity, (o) this.crashHelperProvider.get());
        e.a(orionParkSelectorModalActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionParkSelectorModalActivity, (f) this.androidInjectorProvider.get());
        e.h(orionParkSelectorModalActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionParkSelectorModalActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionParkSelectorModalActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectGlobalCtaAnalyticsHelper(orionParkSelectorModalActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
