package com.disney.wdpro.flutter.commons.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class BaseFlutterFragmentActivity_MembersInjector implements b<BaseFlutterFragmentActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private BaseFlutterFragmentActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13) {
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
        this.flutterEngineManagerProvider = jVar13;
    }

    public static b<BaseFlutterFragmentActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13) {
        return new BaseFlutterFragmentActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectFlutterEngineManager(BaseFlutterFragmentActivity baseFlutterFragmentActivity, FlutterParkEngineManager flutterParkEngineManager) {
        baseFlutterFragmentActivity.flutterEngineManager = flutterParkEngineManager;
    }

    public void injectMembers(BaseFlutterFragmentActivity baseFlutterFragmentActivity) {
        e.e(baseFlutterFragmentActivity, (StickyEventBus) this.busProvider.get());
        e.d(baseFlutterFragmentActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(baseFlutterFragmentActivity, (c.b) this.navigationListenerProvider.get());
        e.b(baseFlutterFragmentActivity, (k) this.analyticsHelperProvider.get());
        e.f(baseFlutterFragmentActivity, (o) this.crashHelperProvider.get());
        e.a(baseFlutterFragmentActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(baseFlutterFragmentActivity, (f) this.androidInjectorProvider.get());
        e.h(baseFlutterFragmentActivity, (Optional) this.screenReporterProvider.get());
        e.i(baseFlutterFragmentActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(baseFlutterFragmentActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(baseFlutterFragmentActivity, (x) this.timeProvider.get());
        g.a(baseFlutterFragmentActivity, (i0) this.navigationBarStrategyProvider.get());
        injectFlutterEngineManager(baseFlutterFragmentActivity, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
