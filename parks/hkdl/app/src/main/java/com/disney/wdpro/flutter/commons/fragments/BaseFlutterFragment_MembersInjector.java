package com.disney.wdpro.flutter.commons.fragments;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class BaseFlutterFragment_MembersInjector implements bl0.b<BaseFlutterFragment> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<n> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;

    private BaseFlutterFragment_MembersInjector(j<qm.j> jVar, j<n> jVar2, j<FlutterParkEngineManager> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.flutterEngineManagerProvider = jVar3;
    }

    public static bl0.b<BaseFlutterFragment> create(j<qm.j> jVar, j<n> jVar2, j<FlutterParkEngineManager> jVar3) {
        return new BaseFlutterFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectAnalyticsHelper(BaseFlutterFragment baseFlutterFragment, qm.j jVar) {
        baseFlutterFragment.analyticsHelper = jVar;
    }

    public static void injectCrashHelper(BaseFlutterFragment baseFlutterFragment, n nVar) {
        baseFlutterFragment.crashHelper = nVar;
    }

    public static void injectFlutterEngineManager(BaseFlutterFragment baseFlutterFragment, FlutterParkEngineManager flutterParkEngineManager) {
        baseFlutterFragment.flutterEngineManager = flutterParkEngineManager;
    }

    public void injectMembers(BaseFlutterFragment baseFlutterFragment) {
        injectAnalyticsHelper(baseFlutterFragment, (qm.j) this.analyticsHelperProvider.get());
        injectCrashHelper(baseFlutterFragment, (n) this.crashHelperProvider.get());
        injectFlutterEngineManager(baseFlutterFragment, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
