package com.disney.wdpro.eservices_ui.commons.base;

import androidx.lifecycle.u1;
import cm.a;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ViewModelBaseActivity_MembersInjector<V> implements b<ViewModelBaseActivity<V>> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ViewModelBaseActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<u1.c> jVar11) {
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
        this.viewModelFactoryProvider = jVar11;
    }

    public static <V> b<ViewModelBaseActivity<V>> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<u1.c> jVar11) {
        return new ViewModelBaseActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static <V> void injectViewModelFactory(ViewModelBaseActivity<V> viewModelBaseActivity, u1.c cVar) {
        viewModelBaseActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ViewModelBaseActivity<V> viewModelBaseActivity) {
        e.e(viewModelBaseActivity, (StickyEventBus) this.busProvider.get());
        e.d(viewModelBaseActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(viewModelBaseActivity, (c.b) this.navigationListenerProvider.get());
        e.b(viewModelBaseActivity, (k) this.analyticsHelperProvider.get());
        e.f(viewModelBaseActivity, (o) this.crashHelperProvider.get());
        e.a(viewModelBaseActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(viewModelBaseActivity, (f) this.androidInjectorProvider.get());
        e.h(viewModelBaseActivity, (Optional) this.screenReporterProvider.get());
        e.i(viewModelBaseActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(viewModelBaseActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(viewModelBaseActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
