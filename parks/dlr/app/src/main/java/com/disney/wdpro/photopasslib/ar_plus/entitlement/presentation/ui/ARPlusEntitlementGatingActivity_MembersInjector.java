package com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusEntitlementGatingActivity_MembersInjector implements sk0.b<ARPlusEntitlementGatingActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ARPlusEntitlementGatingActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13) {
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

    public static sk0.b<ARPlusEntitlementGatingActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13) {
        return new ARPlusEntitlementGatingActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(ARPlusEntitlementGatingActivity aRPlusEntitlementGatingActivity, u1.c cVar) {
        aRPlusEntitlementGatingActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusEntitlementGatingActivity aRPlusEntitlementGatingActivity) {
        e.e(aRPlusEntitlementGatingActivity, (StickyEventBus) this.busProvider.get());
        e.d(aRPlusEntitlementGatingActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(aRPlusEntitlementGatingActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(aRPlusEntitlementGatingActivity, (k) this.analyticsHelperProvider.get());
        e.f(aRPlusEntitlementGatingActivity, (o) this.crashHelperProvider.get());
        e.a(aRPlusEntitlementGatingActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(aRPlusEntitlementGatingActivity, (f) this.androidInjectorProvider.get());
        e.h(aRPlusEntitlementGatingActivity, (Optional) this.screenReporterProvider.get());
        e.i(aRPlusEntitlementGatingActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(aRPlusEntitlementGatingActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(aRPlusEntitlementGatingActivity, (x) this.timeProvider.get());
        g.a(aRPlusEntitlementGatingActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(aRPlusEntitlementGatingActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
