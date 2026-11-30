package com.disney.wdpro.flutter.commons.channels;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B$\b\u0007\u0012\u0019\b\u0001\u0010\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0012J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u001f\u0010\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;", "", "channelProviders", "", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/Set;)V", "engineHandlers", "", "Lio/flutter/embedding/engine/FlutterEngine;", "", "registerGlobalChannels", "", "engine", "registerGlobalChannels$flutter_ref_commons_lib_release", "unregisterChannels", "unregisterChannels$flutter_ref_commons_lib_release", "registerHandler", "handler", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlutterChannelRegistrar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterChannelRegistrar.kt\ncom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1869#2,2:80\n1869#2,2:82\n*S KotlinDebug\n*F\n+ 1 FlutterChannelRegistrar.kt\ncom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar\n*L\n42#1:80,2\n61#1:82,2\n*E\n"})
public class FlutterChannelRegistrar {

    @NotNull
    private static final String TAG = "FlutterChannelRegistrar";

    @NotNull
    private final Set<Provider<MethodChannelHandler>> channelProviders;

    @NotNull
    private final Map<FlutterEngine, List<MethodChannelHandler>> engineHandlers;

    @Inject
    public FlutterChannelRegistrar(@GlobalChannelFactories @NotNull Set<Provider<MethodChannelHandler>> set) {
        Intrinsics.checkNotNullParameter(set, "channelProviders");
        this.channelProviders = set;
        this.engineHandlers = new LinkedHashMap();
    }

    private final void registerHandler(FlutterEngine engine, MethodChannelHandler handler) {
        new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), handler.getChannelName()).setMethodCallHandler(handler);
    }

    public final void registerGlobalChannels$flutter_ref_commons_lib_release(@NotNull FlutterEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        int size = this.channelProviders.size();
        StringBuilder sb = new StringBuilder();
        sb.append("registerGlobalChannels: Registering ");
        sb.append(size);
        sb.append(" global method channel(s)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.channelProviders.iterator();
        while (it.hasNext()) {
            MethodChannelHandler methodChannelHandler = (MethodChannelHandler) ((Provider) it.next()).get();
            Intrinsics.checkNotNull(methodChannelHandler);
            registerHandler(engine, methodChannelHandler);
            arrayList.add(methodChannelHandler);
            String channelName = methodChannelHandler.getChannelName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("registerGlobalChannels: Registered ");
            sb2.append(channelName);
            sb2.append(" channel");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.engineHandlers.put(engine, arrayList);
    }

    public final void unregisterChannels$flutter_ref_commons_lib_release(@NotNull FlutterEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        List<MethodChannelHandler> listRemove = this.engineHandlers.remove(engine);
        if (listRemove != null) {
            int size = listRemove.size();
            StringBuilder sb = new StringBuilder();
            sb.append("unregisterChannels: Disposing ");
            sb.append(size);
            sb.append(" handler(s)");
            for (MethodChannelHandler methodChannelHandler : listRemove) {
                try {
                    methodChannelHandler.dispose();
                    String channelName = methodChannelHandler.getChannelName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("unregisterChannels: Disposed ");
                    sb2.append(channelName);
                } catch (Exception unused) {
                    String channelName2 = methodChannelHandler.getChannelName();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("unregisterChannels: Error disposing ");
                    sb3.append(channelName2);
                }
            }
        }
    }
}
