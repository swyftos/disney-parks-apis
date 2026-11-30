package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class CommerceAPDemographicInfoFragment_MembersInjector implements im0.b<CommerceAPDemographicInfoFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AnnualPassDemographicsHandler> annualPassDemographicsHandlerProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CBCommercePassesManager> cbCommercePassesManagerProvider;
    private final jm0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final jm0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> configuratorProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private CommerceAPDemographicInfoFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> jVar10, jm0.j<AnnualPassDemographicsHandler> jVar11, jm0.j<CBCommercePassesManager> jVar12) {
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

    public static im0.b<CommerceAPDemographicInfoFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> jVar10, jm0.j<AnnualPassDemographicsHandler> jVar11, jm0.j<CBCommercePassesManager> jVar12) {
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
        com.disney.wdpro.commons.g.c(commerceAPDemographicInfoFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(commerceAPDemographicInfoFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(commerceAPDemographicInfoFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(commerceAPDemographicInfoFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(commerceAPDemographicInfoFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(commerceAPDemographicInfoFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(commerceAPDemographicInfoFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectConfigurator(commerceAPDemographicInfoFragment, (CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator) this.configuratorProvider.get());
        injectAnnualPassDemographicsHandler(commerceAPDemographicInfoFragment, (AnnualPassDemographicsHandler) this.annualPassDemographicsHandlerProvider.get());
        injectCbCommercePassesManager(commerceAPDemographicInfoFragment, (CBCommercePassesManager) this.cbCommercePassesManagerProvider.get());
    }
}
