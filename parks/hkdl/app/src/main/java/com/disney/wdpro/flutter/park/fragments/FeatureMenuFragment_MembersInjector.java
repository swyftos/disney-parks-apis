package com.disney.wdpro.flutter.park.fragments;

import bl0.b;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment_MembersInjector;
import com.squareup.otto.Bus;
import dl0.j;
import q70.t;
import q70.v;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FeatureMenuFragment_MembersInjector implements b<FeatureMenuFragment> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<t> badgeCounterViewModelProvider;
    private final j<v> badgeRefreshServiceProvider;
    private final j<Bus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;

    private FeatureMenuFragment_MembersInjector(j<qm.j> jVar, j<n> jVar2, j<FlutterParkEngineManager> jVar3, j<Bus> jVar4, j<t> jVar5, j<v> jVar6) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.flutterEngineManagerProvider = jVar3;
        this.busProvider = jVar4;
        this.badgeCounterViewModelProvider = jVar5;
        this.badgeRefreshServiceProvider = jVar6;
    }

    public static b<FeatureMenuFragment> create(j<qm.j> jVar, j<n> jVar2, j<FlutterParkEngineManager> jVar3, j<Bus> jVar4, j<t> jVar5, j<v> jVar6) {
        return new FeatureMenuFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBadgeCounterViewModel(FeatureMenuFragment featureMenuFragment, t tVar) {
        featureMenuFragment.badgeCounterViewModel = tVar;
    }

    public static void injectBadgeRefreshService(FeatureMenuFragment featureMenuFragment, v vVar) {
        featureMenuFragment.badgeRefreshService = vVar;
    }

    public static void injectBus(FeatureMenuFragment featureMenuFragment, Bus bus) {
        featureMenuFragment.bus = bus;
    }

    public void injectMembers(FeatureMenuFragment featureMenuFragment) {
        BaseFlutterFragment_MembersInjector.injectAnalyticsHelper(featureMenuFragment, (qm.j) this.analyticsHelperProvider.get());
        BaseFlutterFragment_MembersInjector.injectCrashHelper(featureMenuFragment, (n) this.crashHelperProvider.get());
        BaseFlutterFragment_MembersInjector.injectFlutterEngineManager(featureMenuFragment, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
        injectBus(featureMenuFragment, (Bus) this.busProvider.get());
        injectBadgeCounterViewModel(featureMenuFragment, (t) this.badgeCounterViewModelProvider.get());
        injectBadgeRefreshService(featureMenuFragment, (v) this.badgeRefreshServiceProvider.get());
    }
}
