package com.disney.wdpro.flutter.commons.activities;

import bl0.b;
import cl0.f;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.g;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class BaseFlutterFragmentActivity_MembersInjector implements b<BaseFlutterFragmentActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private BaseFlutterFragmentActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13) {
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

    public static b<BaseFlutterFragmentActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13) {
        return new BaseFlutterFragmentActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectFlutterEngineManager(BaseFlutterFragmentActivity baseFlutterFragmentActivity, FlutterParkEngineManager flutterParkEngineManager) {
        baseFlutterFragmentActivity.flutterEngineManager = flutterParkEngineManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(BaseFlutterFragmentActivity baseFlutterFragmentActivity) {
        e.e(baseFlutterFragmentActivity, (StickyEventBus) this.busProvider.get());
        e.d(baseFlutterFragmentActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(baseFlutterFragmentActivity, (c.b) this.navigationListenerProvider.get());
        e.b(baseFlutterFragmentActivity, (qm.j) this.analyticsHelperProvider.get());
        e.f(baseFlutterFragmentActivity, (n) this.crashHelperProvider.get());
        e.a(baseFlutterFragmentActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(baseFlutterFragmentActivity, (f) this.androidInjectorProvider.get());
        e.h(baseFlutterFragmentActivity, (Optional) this.screenReporterProvider.get());
        e.i(baseFlutterFragmentActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(baseFlutterFragmentActivity, (SecretConfig) this.secretConfigProvider.get());
        g.b(baseFlutterFragmentActivity, (x) this.timeProvider.get());
        g.a(baseFlutterFragmentActivity, (i0) this.navigationBarStrategyProvider.get());
        injectFlutterEngineManager(baseFlutterFragmentActivity, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
