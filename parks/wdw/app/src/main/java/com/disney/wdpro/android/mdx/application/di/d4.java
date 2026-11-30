package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: classes32.dex */
public final class d4 implements jm0.e<com.disney.wdpro.park.settings.a0> {
    private final jm0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final k3 module;

    private d4(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar) {
        this.module = k3Var;
        this.flutterEngineManagerProvider = jVar;
    }

    public static d4 a(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar) {
        return new d4(k3Var, jVar);
    }

    public static com.disney.wdpro.park.settings.a0 c(k3 k3Var, FlutterParkEngineManager flutterParkEngineManager) {
        return (com.disney.wdpro.park.settings.a0) jm0.i.e(k3Var.w(flutterParkEngineManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.a0 get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
