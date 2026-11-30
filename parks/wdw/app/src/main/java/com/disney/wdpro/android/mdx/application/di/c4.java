package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: classes32.dex */
public final class c4 implements jm0.e<com.disney.wdpro.park.settings.z> {
    private final jm0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final k3 module;

    private c4(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar) {
        this.module = k3Var;
        this.flutterEngineManagerProvider = jVar;
    }

    public static c4 a(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar) {
        return new c4(k3Var, jVar);
    }

    public static com.disney.wdpro.park.settings.z c(k3 k3Var, FlutterParkEngineManager flutterParkEngineManager) {
        return (com.disney.wdpro.park.settings.z) jm0.i.e(k3Var.v(flutterParkEngineManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.z get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
