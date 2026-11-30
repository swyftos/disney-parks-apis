package com.disney.wdpro.flutter.commons;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FlutterParkEngineManager_Factory implements e<FlutterParkEngineManager> {
    private final j<FlutterChannelRegistrar> channelRegistrarProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;

    private FlutterParkEngineManager_Factory(j<Context> jVar, j<o> jVar2, j<FlutterChannelRegistrar> jVar3) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.channelRegistrarProvider = jVar3;
    }

    public static FlutterParkEngineManager_Factory create(j<Context> jVar, j<o> jVar2, j<FlutterChannelRegistrar> jVar3) {
        return new FlutterParkEngineManager_Factory(jVar, jVar2, jVar3);
    }

    public static FlutterParkEngineManager newInstance(Context context, o oVar, FlutterChannelRegistrar flutterChannelRegistrar) {
        return new FlutterParkEngineManager(context, oVar, flutterChannelRegistrar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterParkEngineManager m146get() {
        return newInstance((Context) this.contextProvider.get(), (o) this.crashHelperProvider.get(), (FlutterChannelRegistrar) this.channelRegistrarProvider.get());
    }
}
