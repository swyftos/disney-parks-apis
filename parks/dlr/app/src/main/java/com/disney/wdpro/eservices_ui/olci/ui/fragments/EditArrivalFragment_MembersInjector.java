package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditArrivalPresenter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditArrivalFragment_MembersInjector implements sk0.b<EditArrivalFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<EditArrivalPresenter> presenterProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private EditArrivalFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<EditArrivalPresenter> jVar9) {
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

    public static sk0.b<EditArrivalFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<EditArrivalPresenter> jVar9) {
        return new EditArrivalFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(EditArrivalFragment editArrivalFragment, EditArrivalPresenter editArrivalPresenter) {
        editArrivalFragment.presenter = editArrivalPresenter;
    }

    public void injectMembers(EditArrivalFragment editArrivalFragment) {
        com.disney.wdpro.commons.g.d(editArrivalFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(editArrivalFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(editArrivalFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(editArrivalFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(editArrivalFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(editArrivalFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(editArrivalFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(editArrivalFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectPresenter(editArrivalFragment, (EditArrivalPresenter) this.presenterProvider.get());
    }
}
