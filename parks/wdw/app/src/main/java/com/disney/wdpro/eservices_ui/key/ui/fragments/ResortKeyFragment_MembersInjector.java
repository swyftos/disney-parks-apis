package com.disney.wdpro.eservices_ui.key.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.eservices_ui.key.mvp.presenter.ResortKeyPresenter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyFragment_MembersInjector implements im0.b<ResortKeyFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ResortKeyPresenter> presenterProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private ResortKeyFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<ResortKeyPresenter> jVar9) {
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

    public static im0.b<ResortKeyFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<ResortKeyPresenter> jVar9) {
        return new ResortKeyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(ResortKeyFragment resortKeyFragment, ResortKeyPresenter resortKeyPresenter) {
        resortKeyFragment.presenter = resortKeyPresenter;
    }

    public void injectMembers(ResortKeyFragment resortKeyFragment) {
        g.d(resortKeyFragment, (StickyEventBus) this.busProvider.get());
        g.a(resortKeyFragment, (k) this.analyticsHelperProvider.get());
        g.c(resortKeyFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(resortKeyFragment, (o) this.crashHelperProvider.get());
        g.f(resortKeyFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(resortKeyFragment, (Optional) this.screenReporterProvider.get());
        g.h(resortKeyFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(resortKeyFragment, (f) this.androidInjectorProvider.get());
        injectPresenter(resortKeyFragment, (ResortKeyPresenter) this.presenterProvider.get());
    }
}
