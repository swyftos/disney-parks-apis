package com.disney.wdpro.secommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsListingPresenter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventTicketsListingFragment_MembersInjector implements sk0.b<SpecialEventTicketsListingFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider2;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<SpecialEventsListingPresenter> presenterProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private SpecialEventTicketsListingFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<SpecialEventsListingPresenter> jVar14, j<UniversalCheckoutDataManager> jVar15, j<CBCommerceSpecialEventsManager> jVar16) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.configurationProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.commonsEnvironmentProvider = jVar12;
        this.cbCommerceSpecialEventsManagerProvider = jVar13;
        this.presenterProvider = jVar14;
        this.universalCheckoutDataManagerProvider = jVar15;
        this.cbCommerceSpecialEventsManagerProvider2 = jVar16;
    }

    public static sk0.b<SpecialEventTicketsListingFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<SpecialEventsListingPresenter> jVar14, j<UniversalCheckoutDataManager> jVar15, j<CBCommerceSpecialEventsManager> jVar16) {
        return new SpecialEventTicketsListingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectCbCommerceSpecialEventsManager(SpecialEventTicketsListingFragment specialEventTicketsListingFragment, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        specialEventTicketsListingFragment.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectPresenter(SpecialEventTicketsListingFragment specialEventTicketsListingFragment, SpecialEventsListingPresenter specialEventsListingPresenter) {
        specialEventTicketsListingFragment.presenter = specialEventsListingPresenter;
    }

    public static void injectUniversalCheckoutDataManager(SpecialEventTicketsListingFragment specialEventTicketsListingFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        specialEventTicketsListingFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(SpecialEventTicketsListingFragment specialEventTicketsListingFragment) {
        g.d(specialEventTicketsListingFragment, (StickyEventBus) this.busProvider.get());
        g.a(specialEventTicketsListingFragment, (k) this.analyticsHelperProvider.get());
        g.c(specialEventTicketsListingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(specialEventTicketsListingFragment, (o) this.crashHelperProvider.get());
        g.f(specialEventTicketsListingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(specialEventTicketsListingFragment, (Optional) this.screenReporterProvider.get());
        g.h(specialEventTicketsListingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(specialEventTicketsListingFragment, (f) this.androidInjectorProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectConfiguration(specialEventTicketsListingFragment, (SpecialEventCommerceConfiguration) this.configurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(specialEventTicketsListingFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectAppVersionUtils(specialEventTicketsListingFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(specialEventTicketsListingFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCbCommerceSpecialEventsManager(specialEventTicketsListingFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
        injectPresenter(specialEventTicketsListingFragment, (SpecialEventsListingPresenter) this.presenterProvider.get());
        injectUniversalCheckoutDataManager(specialEventTicketsListingFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCbCommerceSpecialEventsManager(specialEventTicketsListingFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider2.get());
    }
}
