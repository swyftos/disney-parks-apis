package com.disney.wdpro.base_sales_ui_lib.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class BaseOrderSummaryFragment_MembersInjector implements im0.b<BaseOrderSummaryFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private BaseOrderSummaryFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.residentOfferManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
    }

    public static im0.b<BaseOrderSummaryFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11) {
        return new BaseOrderSummaryFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAppVersionUtils(BaseOrderSummaryFragment baseOrderSummaryFragment, com.disney.wdpro.commons.utils.a aVar) {
        baseOrderSummaryFragment.appVersionUtils = aVar;
    }

    public static void injectRemoteConfiguration(BaseOrderSummaryFragment baseOrderSummaryFragment, RemoteConfiguration remoteConfiguration) {
        baseOrderSummaryFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectResidentOfferManager(BaseOrderSummaryFragment baseOrderSummaryFragment, ResidentOfferManager residentOfferManager) {
        baseOrderSummaryFragment.residentOfferManager = residentOfferManager;
    }

    public void injectMembers(BaseOrderSummaryFragment baseOrderSummaryFragment) {
        g.d(baseOrderSummaryFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseOrderSummaryFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseOrderSummaryFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(baseOrderSummaryFragment, (o) this.crashHelperProvider.get());
        g.f(baseOrderSummaryFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseOrderSummaryFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseOrderSummaryFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseOrderSummaryFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectResidentOfferManager(baseOrderSummaryFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        injectRemoteConfiguration(baseOrderSummaryFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(baseOrderSummaryFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
