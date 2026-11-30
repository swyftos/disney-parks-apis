package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import androidx.lifecycle.u1;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusLensPreviewActivity_MembersInjector implements sk0.b<ARPlusLensPreviewActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private ARPlusLensPreviewActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar12, tk0.j<u1.c> jVar13) {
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

    public static sk0.b<ARPlusLensPreviewActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar12, tk0.j<u1.c> jVar13) {
        return new ARPlusLensPreviewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(ARPlusLensPreviewActivity aRPlusLensPreviewActivity, u1.c cVar) {
        aRPlusLensPreviewActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        com.disney.wdpro.commons.e.e(aRPlusLensPreviewActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(aRPlusLensPreviewActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(aRPlusLensPreviewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(aRPlusLensPreviewActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(aRPlusLensPreviewActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(aRPlusLensPreviewActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(aRPlusLensPreviewActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(aRPlusLensPreviewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(aRPlusLensPreviewActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(aRPlusLensPreviewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(aRPlusLensPreviewActivity, (com.disney.wdpro.commons.x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(aRPlusLensPreviewActivity, (com.disney.wdpro.support.bottombar.i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(aRPlusLensPreviewActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
