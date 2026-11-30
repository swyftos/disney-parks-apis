package com.disney.wdpro.dlr.di;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w2 implements tk0.e<com.disney.wdpro.park.settings.z> {
    private final tk0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final a1 module;

    private w2(a1 a1Var, tk0.j<FlutterParkEngineManager> jVar) {
        this.module = a1Var;
        this.flutterEngineManagerProvider = jVar;
    }

    public static w2 a(a1 a1Var, tk0.j<FlutterParkEngineManager> jVar) {
        return new w2(a1Var, jVar);
    }

    public static com.disney.wdpro.park.settings.z c(a1 a1Var, FlutterParkEngineManager flutterParkEngineManager) {
        return (com.disney.wdpro.park.settings.z) tk0.i.e(a1Var.X(flutterParkEngineManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.z get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
