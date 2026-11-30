package com.disney.wdpro.ma.orion.ui.legal;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionLegalDetailsActivity_MembersInjector implements im0.b<OrionLegalDetailsActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private OrionLegalDetailsActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<OrionGlobalCtaAnalyticsHelper> jVar11) {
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

    public static im0.b<OrionLegalDetailsActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<OrionGlobalCtaAnalyticsHelper> jVar11) {
        return new OrionLegalDetailsActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionLegalDetailsActivity orionLegalDetailsActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionLegalDetailsActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public void injectMembers(OrionLegalDetailsActivity orionLegalDetailsActivity) {
        e.e(orionLegalDetailsActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionLegalDetailsActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionLegalDetailsActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(orionLegalDetailsActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionLegalDetailsActivity, (o) this.crashHelperProvider.get());
        e.a(orionLegalDetailsActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionLegalDetailsActivity, (f) this.androidInjectorProvider.get());
        e.h(orionLegalDetailsActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionLegalDetailsActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionLegalDetailsActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectGlobalCtaAnalyticsHelper(orionLegalDetailsActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
