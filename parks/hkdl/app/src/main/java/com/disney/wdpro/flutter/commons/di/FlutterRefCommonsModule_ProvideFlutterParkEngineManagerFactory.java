package com.disney.wdpro.flutter.commons.di;

import android.content.Context;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import dl0.e;
import dl0.i;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory implements e<FlutterParkEngineManager> {
    private final j<FlutterChannelRegistrar> channelRegistrarProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;

    private FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory(j<Context> jVar, j<n> jVar2, j<FlutterChannelRegistrar> jVar3) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.channelRegistrarProvider = jVar3;
    }

    public static FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory create(j<Context> jVar, j<n> jVar2, j<FlutterChannelRegistrar> jVar3) {
        return new FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory(jVar, jVar2, jVar3);
    }

    public static FlutterParkEngineManager provideFlutterParkEngineManager(Context context, n nVar, FlutterChannelRegistrar flutterChannelRegistrar) {
        return (FlutterParkEngineManager) i.e(FlutterRefCommonsModule.provideFlutterParkEngineManager(context, nVar, flutterChannelRegistrar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterParkEngineManager m256get() {
        return provideFlutterParkEngineManager((Context) this.contextProvider.get(), (n) this.crashHelperProvider.get(), (FlutterChannelRegistrar) this.channelRegistrarProvider.get());
    }
}
