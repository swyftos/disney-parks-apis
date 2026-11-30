package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ConfirmationPresenter;
import com.disney.wdpro.commons.x;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConfirmationFragment_MembersInjector implements sk0.b<ConfirmationFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final tk0.j<ConfirmationPresenter> confirmationPresenterProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;

    private ConfirmationFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ConfirmationPresenter> jVar10, tk0.j<x> jVar11, tk0.j<com.disney.wdpro.commons.settings.f> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.confirmationPresenterProvider = jVar10;
        this.timeProvider = jVar11;
        this.secretConfigProvider = jVar12;
    }

    public static sk0.b<ConfirmationFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ConfirmationPresenter> jVar10, tk0.j<x> jVar11, tk0.j<com.disney.wdpro.commons.settings.f> jVar12) {
        return new ConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectConfirmationPresenter(ConfirmationFragment confirmationFragment, ConfirmationPresenter confirmationPresenter) {
        confirmationFragment.confirmationPresenter = confirmationPresenter;
    }

    public static void injectSecretConfig(ConfirmationFragment confirmationFragment, com.disney.wdpro.commons.settings.f fVar) {
        confirmationFragment.secretConfig = fVar;
    }

    public static void injectTime(ConfirmationFragment confirmationFragment, x xVar) {
        confirmationFragment.time = xVar;
    }

    public void injectMembers(ConfirmationFragment confirmationFragment) {
        com.disney.wdpro.commons.g.d(confirmationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(confirmationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(confirmationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(confirmationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(confirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(confirmationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(confirmationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(confirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(confirmationFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectConfirmationPresenter(confirmationFragment, (ConfirmationPresenter) this.confirmationPresenterProvider.get());
        injectTime(confirmationFragment, (x) this.timeProvider.get());
        injectSecretConfig(confirmationFragment, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
    }
}
