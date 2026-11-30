package com.disney.wdpro.flutter.commons.di;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory implements e<FlutterParkEngineManager> {
    private final j<FlutterChannelRegistrar> channelRegistrarProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;

    private FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory(j<Context> jVar, j<o> jVar2, j<FlutterChannelRegistrar> jVar3) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.channelRegistrarProvider = jVar3;
    }

    public static FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory create(j<Context> jVar, j<o> jVar2, j<FlutterChannelRegistrar> jVar3) {
        return new FlutterRefCommonsModule_ProvideFlutterParkEngineManagerFactory(jVar, jVar2, jVar3);
    }

    public static FlutterParkEngineManager provideFlutterParkEngineManager(Context context, o oVar, FlutterChannelRegistrar flutterChannelRegistrar) {
        return (FlutterParkEngineManager) i.e(FlutterRefCommonsModule.provideFlutterParkEngineManager(context, oVar, flutterChannelRegistrar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterParkEngineManager m149get() {
        return provideFlutterParkEngineManager((Context) this.contextProvider.get(), (o) this.crashHelperProvider.get(), (FlutterChannelRegistrar) this.channelRegistrarProvider.get());
    }
}
