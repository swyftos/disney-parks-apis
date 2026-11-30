package com.disney.wdpro.flutter.park.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment_MembersInjector;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.badging.w;
import com.squareup.otto.Bus;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FeatureMenuFragment_MembersInjector implements b<FeatureMenuFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<u> badgeCounterViewModelProvider;
    private final j<w> badgeRefreshServiceProvider;
    private final j<Bus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;

    private FeatureMenuFragment_MembersInjector(j<k> jVar, j<o> jVar2, j<FlutterParkEngineManager> jVar3, j<Bus> jVar4, j<u> jVar5, j<w> jVar6) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.flutterEngineManagerProvider = jVar3;
        this.busProvider = jVar4;
        this.badgeCounterViewModelProvider = jVar5;
        this.badgeRefreshServiceProvider = jVar6;
    }

    public static b<FeatureMenuFragment> create(j<k> jVar, j<o> jVar2, j<FlutterParkEngineManager> jVar3, j<Bus> jVar4, j<u> jVar5, j<w> jVar6) {
        return new FeatureMenuFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectBadgeCounterViewModel(FeatureMenuFragment featureMenuFragment, u uVar) {
        featureMenuFragment.badgeCounterViewModel = uVar;
    }

    public static void injectBadgeRefreshService(FeatureMenuFragment featureMenuFragment, w wVar) {
        featureMenuFragment.badgeRefreshService = wVar;
    }

    public static void injectBus(FeatureMenuFragment featureMenuFragment, Bus bus) {
        featureMenuFragment.bus = bus;
    }

    public void injectMembers(FeatureMenuFragment featureMenuFragment) {
        BaseFlutterFragment_MembersInjector.injectAnalyticsHelper(featureMenuFragment, (k) this.analyticsHelperProvider.get());
        BaseFlutterFragment_MembersInjector.injectCrashHelper(featureMenuFragment, (o) this.crashHelperProvider.get());
        BaseFlutterFragment_MembersInjector.injectFlutterEngineManager(featureMenuFragment, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
        injectBus(featureMenuFragment, (Bus) this.busProvider.get());
        injectBadgeCounterViewModel(featureMenuFragment, (u) this.badgeCounterViewModelProvider.get());
        injectBadgeRefreshService(featureMenuFragment, (w) this.badgeRefreshServiceProvider.get());
    }
}
