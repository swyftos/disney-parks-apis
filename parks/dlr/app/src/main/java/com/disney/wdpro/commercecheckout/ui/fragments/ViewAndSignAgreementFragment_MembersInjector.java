package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ViewAndSignAgreementPresenter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewAndSignAgreementFragment_MembersInjector implements sk0.b<ViewAndSignAgreementFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ViewAndSignAgreementPresenter> presenterProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private ViewAndSignAgreementFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ViewAndSignAgreementPresenter> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.presenterProvider = jVar10;
    }

    public static sk0.b<ViewAndSignAgreementFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ViewAndSignAgreementPresenter> jVar10) {
        return new ViewAndSignAgreementFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectPresenter(ViewAndSignAgreementFragment viewAndSignAgreementFragment, ViewAndSignAgreementPresenter viewAndSignAgreementPresenter) {
        viewAndSignAgreementFragment.presenter = viewAndSignAgreementPresenter;
    }

    public void injectMembers(ViewAndSignAgreementFragment viewAndSignAgreementFragment) {
        com.disney.wdpro.commons.g.d(viewAndSignAgreementFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(viewAndSignAgreementFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(viewAndSignAgreementFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(viewAndSignAgreementFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(viewAndSignAgreementFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(viewAndSignAgreementFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(viewAndSignAgreementFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(viewAndSignAgreementFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(viewAndSignAgreementFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectPresenter(viewAndSignAgreementFragment, (ViewAndSignAgreementPresenter) this.presenterProvider.get());
    }
}
