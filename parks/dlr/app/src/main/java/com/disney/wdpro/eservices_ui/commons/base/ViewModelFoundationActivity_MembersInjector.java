package com.disney.wdpro.eservices_ui.commons.base;

import androidx.lifecycle.u1;
import cm.a;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ViewModelFoundationActivity_MembersInjector<V> implements b<ViewModelFoundationActivity<V>> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ViewModelFoundationActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static <V> b<ViewModelFoundationActivity<V>> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13) {
        return new ViewModelFoundationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static <V> void injectViewModelFactory(ViewModelFoundationActivity<V> viewModelFoundationActivity, u1.c cVar) {
        viewModelFoundationActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ViewModelFoundationActivity<V> viewModelFoundationActivity) {
        e.e(viewModelFoundationActivity, (StickyEventBus) this.busProvider.get());
        e.d(viewModelFoundationActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(viewModelFoundationActivity, (c.b) this.navigationListenerProvider.get());
        e.b(viewModelFoundationActivity, (k) this.analyticsHelperProvider.get());
        e.f(viewModelFoundationActivity, (o) this.crashHelperProvider.get());
        e.a(viewModelFoundationActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(viewModelFoundationActivity, (f) this.androidInjectorProvider.get());
        e.h(viewModelFoundationActivity, (Optional) this.screenReporterProvider.get());
        e.i(viewModelFoundationActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(viewModelFoundationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(viewModelFoundationActivity, (x) this.timeProvider.get());
        g.a(viewModelFoundationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(viewModelFoundationActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
