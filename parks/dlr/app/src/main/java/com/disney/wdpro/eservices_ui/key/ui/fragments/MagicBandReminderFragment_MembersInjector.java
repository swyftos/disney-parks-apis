package com.disney.wdpro.eservices_ui.key.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.eservices_ui.key.mvp.presenter.MagicBandReminderPresenter;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class MagicBandReminderFragment_MembersInjector implements sk0.b<MagicBandReminderFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<MagicBandReminderPresenter> presenterProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private MagicBandReminderFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<MagicBandReminderPresenter> jVar9) {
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

    public static sk0.b<MagicBandReminderFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<MagicBandReminderPresenter> jVar9) {
        return new MagicBandReminderFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectPresenter(MagicBandReminderFragment magicBandReminderFragment, MagicBandReminderPresenter magicBandReminderPresenter) {
        magicBandReminderFragment.presenter = magicBandReminderPresenter;
    }

    public void injectMembers(MagicBandReminderFragment magicBandReminderFragment) {
        g.d(magicBandReminderFragment, (StickyEventBus) this.busProvider.get());
        g.a(magicBandReminderFragment, (k) this.analyticsHelperProvider.get());
        g.c(magicBandReminderFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(magicBandReminderFragment, (o) this.crashHelperProvider.get());
        g.f(magicBandReminderFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(magicBandReminderFragment, (Optional) this.screenReporterProvider.get());
        g.h(magicBandReminderFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(magicBandReminderFragment, (f) this.androidInjectorProvider.get());
        injectPresenter(magicBandReminderFragment, (MagicBandReminderPresenter) this.presenterProvider.get());
    }
}
