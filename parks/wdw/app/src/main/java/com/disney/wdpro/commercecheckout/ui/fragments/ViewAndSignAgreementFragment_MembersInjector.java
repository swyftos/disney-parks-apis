package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ViewAndSignAgreementPresenter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class ViewAndSignAgreementFragment_MembersInjector implements im0.b<ViewAndSignAgreementFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ViewAndSignAgreementPresenter> presenterProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private ViewAndSignAgreementFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<ViewAndSignAgreementPresenter> jVar10) {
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

    public static im0.b<ViewAndSignAgreementFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<ViewAndSignAgreementPresenter> jVar10) {
        return new ViewAndSignAgreementFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectPresenter(ViewAndSignAgreementFragment viewAndSignAgreementFragment, ViewAndSignAgreementPresenter viewAndSignAgreementPresenter) {
        viewAndSignAgreementFragment.presenter = viewAndSignAgreementPresenter;
    }

    public void injectMembers(ViewAndSignAgreementFragment viewAndSignAgreementFragment) {
        com.disney.wdpro.commons.g.d(viewAndSignAgreementFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(viewAndSignAgreementFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(viewAndSignAgreementFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(viewAndSignAgreementFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(viewAndSignAgreementFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(viewAndSignAgreementFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(viewAndSignAgreementFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(viewAndSignAgreementFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(viewAndSignAgreementFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectPresenter(viewAndSignAgreementFragment, (ViewAndSignAgreementPresenter) this.presenterProvider.get());
    }
}
