package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CommerceAPDemographicInfoFragment_MembersInjector implements sk0.b<CommerceAPDemographicInfoFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<AnnualPassDemographicsHandler> annualPassDemographicsHandlerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CBCommercePassesManager> cbCommercePassesManagerProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final tk0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> configuratorProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private CommerceAPDemographicInfoFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> jVar10, tk0.j<AnnualPassDemographicsHandler> jVar11, tk0.j<CBCommercePassesManager> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.configuratorProvider = jVar10;
        this.annualPassDemographicsHandlerProvider = jVar11;
        this.cbCommercePassesManagerProvider = jVar12;
    }

    public static sk0.b<CommerceAPDemographicInfoFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> jVar10, tk0.j<AnnualPassDemographicsHandler> jVar11, tk0.j<CBCommercePassesManager> jVar12) {
        return new CommerceAPDemographicInfoFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAnnualPassDemographicsHandler(CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment, AnnualPassDemographicsHandler annualPassDemographicsHandler) {
        commerceAPDemographicInfoFragment.annualPassDemographicsHandler = annualPassDemographicsHandler;
    }

    public static void injectCbCommercePassesManager(CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment, CBCommercePassesManager cBCommercePassesManager) {
        commerceAPDemographicInfoFragment.cbCommercePassesManager = cBCommercePassesManager;
    }

    public static void injectConfigurator(CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment, CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator demographicDataFragmentConfigurator) {
        commerceAPDemographicInfoFragment.configurator = demographicDataFragmentConfigurator;
    }

    public void injectMembers(CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment) {
        com.disney.wdpro.commons.g.d(commerceAPDemographicInfoFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(commerceAPDemographicInfoFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(commerceAPDemographicInfoFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(commerceAPDemographicInfoFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(commerceAPDemographicInfoFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(commerceAPDemographicInfoFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(commerceAPDemographicInfoFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(commerceAPDemographicInfoFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(commerceAPDemographicInfoFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectConfigurator(commerceAPDemographicInfoFragment, (CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator) this.configuratorProvider.get());
        injectAnnualPassDemographicsHandler(commerceAPDemographicInfoFragment, (AnnualPassDemographicsHandler) this.annualPassDemographicsHandlerProvider.get());
        injectCbCommercePassesManager(commerceAPDemographicInfoFragment, (CBCommercePassesManager) this.cbCommercePassesManagerProvider.get());
    }
}
