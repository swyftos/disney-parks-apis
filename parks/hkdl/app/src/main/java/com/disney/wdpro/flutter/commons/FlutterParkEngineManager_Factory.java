package com.disney.wdpro.flutter.commons;

import android.content.Context;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FlutterParkEngineManager_Factory implements e<FlutterParkEngineManager> {
    private final j<FlutterChannelRegistrar> channelRegistrarProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;

    private FlutterParkEngineManager_Factory(j<Context> jVar, j<n> jVar2, j<FlutterChannelRegistrar> jVar3) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.channelRegistrarProvider = jVar3;
    }

    public static FlutterParkEngineManager_Factory create(j<Context> jVar, j<n> jVar2, j<FlutterChannelRegistrar> jVar3) {
        return new FlutterParkEngineManager_Factory(jVar, jVar2, jVar3);
    }

    public static FlutterParkEngineManager newInstance(Context context, n nVar, FlutterChannelRegistrar flutterChannelRegistrar) {
        return new FlutterParkEngineManager(context, nVar, flutterChannelRegistrar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterParkEngineManager m253get() {
        return newInstance((Context) this.contextProvider.get(), (n) this.crashHelperProvider.get(), (FlutterChannelRegistrar) this.channelRegistrarProvider.get());
    }
}
