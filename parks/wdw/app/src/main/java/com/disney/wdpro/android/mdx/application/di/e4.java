package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionMapNavigator;

/* JADX INFO: loaded from: classes32.dex */
public final class e4 implements jm0.e<com.disney.wdpro.park.settings.c0> {
    private final jm0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final k3 module;
    private final jm0.j<OrionMapNavigator> orionMapNavigatorProvider;

    private e4(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar, jm0.j<OrionMapNavigator> jVar2) {
        this.module = k3Var;
        this.flutterEngineManagerProvider = jVar;
        this.orionMapNavigatorProvider = jVar2;
    }

    public static e4 a(k3 k3Var, jm0.j<FlutterParkEngineManager> jVar, jm0.j<OrionMapNavigator> jVar2) {
        return new e4(k3Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.settings.c0 c(k3 k3Var, FlutterParkEngineManager flutterParkEngineManager, OrionMapNavigator orionMapNavigator) {
        return (com.disney.wdpro.park.settings.c0) jm0.i.e(k3Var.x(flutterParkEngineManager, orionMapNavigator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.c0 get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get(), (OrionMapNavigator) this.orionMapNavigatorProvider.get());
    }
}
