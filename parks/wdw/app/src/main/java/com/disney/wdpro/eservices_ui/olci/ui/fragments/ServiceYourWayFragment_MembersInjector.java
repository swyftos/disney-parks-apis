package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditServiceYourWayPresenter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class ServiceYourWayFragment_MembersInjector implements im0.b<ServiceYourWayFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<EditServiceYourWayPresenter> presenterProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private ServiceYourWayFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<EditServiceYourWayPresenter> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.presenterProvider = jVar9;
    }

    public static im0.b<ServiceYourWayFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<EditServiceYourWayPresenter> jVar9) {
        return new ServiceYourWayFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(ServiceYourWayFragment serviceYourWayFragment, EditServiceYourWayPresenter editServiceYourWayPresenter) {
        serviceYourWayFragment.presenter = editServiceYourWayPresenter;
    }

    public void injectMembers(ServiceYourWayFragment serviceYourWayFragment) {
        com.disney.wdpro.commons.g.d(serviceYourWayFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(serviceYourWayFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(serviceYourWayFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(serviceYourWayFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(serviceYourWayFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(serviceYourWayFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(serviceYourWayFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(serviceYourWayFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectPresenter(serviceYourWayFragment, (EditServiceYourWayPresenter) this.presenterProvider.get());
    }
}
