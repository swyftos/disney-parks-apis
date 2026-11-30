package com.disney.wdpro.flutter.commons.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class BaseFlutterFragment_MembersInjector implements sk0.b<BaseFlutterFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;

    private BaseFlutterFragment_MembersInjector(j<k> jVar, j<o> jVar2, j<FlutterParkEngineManager> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.flutterEngineManagerProvider = jVar3;
    }

    public static sk0.b<BaseFlutterFragment> create(j<k> jVar, j<o> jVar2, j<FlutterParkEngineManager> jVar3) {
        return new BaseFlutterFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectAnalyticsHelper(BaseFlutterFragment baseFlutterFragment, k kVar) {
        baseFlutterFragment.analyticsHelper = kVar;
    }

    public static void injectCrashHelper(BaseFlutterFragment baseFlutterFragment, o oVar) {
        baseFlutterFragment.crashHelper = oVar;
    }

    public static void injectFlutterEngineManager(BaseFlutterFragment baseFlutterFragment, FlutterParkEngineManager flutterParkEngineManager) {
        baseFlutterFragment.flutterEngineManager = flutterParkEngineManager;
    }

    public void injectMembers(BaseFlutterFragment baseFlutterFragment) {
        injectAnalyticsHelper(baseFlutterFragment, (k) this.analyticsHelperProvider.get());
        injectCrashHelper(baseFlutterFragment, (o) this.crashHelperProvider.get());
        injectFlutterEngineManager(baseFlutterFragment, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
