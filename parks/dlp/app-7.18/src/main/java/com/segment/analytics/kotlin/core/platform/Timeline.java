package com.segment.analytics.kotlin.core.platform;

import com.google.firebase.messaging.Constants;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.ErrorsKt;
import com.segment.analytics.kotlin.core.Telemetry;
import com.urbanairship.AirshipConfigOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u0015J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ%\u0010\u001b\u001a\u0004\u0018\u0001H\u001f\"\b\b\u0000\u0010\u001f*\u00020\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001f0!¢\u0006\u0002\u0010\"J$\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u001f0$\"\b\b\u0000\u0010\u001f*\u00020\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001f0!JA\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010&\u001a\u00020\u00172/\b\u0002\u0010'\u001a)\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0015j\u0004\u0018\u0001`*J\u000e\u0010+\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006,"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/Timeline;", "", "()V", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "getAnalytics", "()Lcom/segment/analytics/kotlin/core/Analytics;", "setAnalytics", "(Lcom/segment/analytics/kotlin/core/Analytics;)V", "plugins", "", "Lcom/segment/analytics/kotlin/core/platform/Plugin$Type;", "Lcom/segment/analytics/kotlin/core/platform/Mediator;", "getPlugins$core", "()Ljava/util/Map;", "add", "", "plugin", "Lcom/segment/analytics/kotlin/core/platform/Plugin;", "applyClosure", "closure", "Lkotlin/Function1;", "applyPlugins", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "mediator", "event", "type", "find", "Lcom/segment/analytics/kotlin/core/platform/DestinationPlugin;", "destination", "", "T", "pluginClass", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/segment/analytics/kotlin/core/platform/Plugin;", "findAll", "", "process", "incomingEvent", "enrichmentClosure", "Lkotlin/ParameterName;", "name", "Lcom/segment/analytics/kotlin/core/platform/EnrichmentClosure;", "remove", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeline.kt\ncom/segment/analytics/kotlin/core/platform/Timeline\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,155:1\n215#2,2:156\n215#2,2:158\n215#2,2:160\n215#2,2:162\n*S KotlinDebug\n*F\n+ 1 Timeline.kt\ncom/segment/analytics/kotlin/core/platform/Timeline\n*L\n45#1:156,2\n116#1:158,2\n131#1:160,2\n149#1:162,2\n*E\n"})
public final class Timeline {
    public Analytics analytics;
    private final Map plugins;

    public Timeline() {
        CopyOnWriteArrayList copyOnWriteArrayList = null;
        int i = 1;
        this.plugins = MapsKt.mapOf(TuplesKt.to(Plugin.Type.Before, new Mediator(copyOnWriteArrayList, i, copyOnWriteArrayList)), TuplesKt.to(Plugin.Type.Enrichment, new Mediator(copyOnWriteArrayList, i, copyOnWriteArrayList)), TuplesKt.to(Plugin.Type.Destination, new Mediator(copyOnWriteArrayList, i, copyOnWriteArrayList)), TuplesKt.to(Plugin.Type.After, new Mediator(copyOnWriteArrayList, i, copyOnWriteArrayList)), TuplesKt.to(Plugin.Type.Utility, new Mediator(copyOnWriteArrayList, i, copyOnWriteArrayList)));
    }

    @NotNull
    public final Map<Plugin.Type, Mediator> getPlugins$core() {
        return this.plugins;
    }

    @NotNull
    public final Analytics getAnalytics() {
        Analytics analytics = this.analytics;
        if (analytics != null) {
            return analytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AirshipConfigOptions.FEATURE_ANALYTICS);
        return null;
    }

    public final void setAnalytics(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<set-?>");
        this.analytics = analytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseEvent process$default(Timeline timeline, BaseEvent baseEvent, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return timeline.process(baseEvent, function1);
    }

    @Nullable
    public final BaseEvent process(@NotNull BaseEvent incomingEvent, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichmentClosure) {
        Intrinsics.checkNotNullParameter(incomingEvent, "incomingEvent");
        Object objApplyPlugins = applyPlugins(Plugin.Type.Enrichment, applyPlugins(Plugin.Type.Before, incomingEvent));
        if (enrichmentClosure != null) {
            objApplyPlugins = enrichmentClosure.invoke(objApplyPlugins);
        }
        BaseEvent baseEvent = (BaseEvent) objApplyPlugins;
        applyPlugins(Plugin.Type.Destination, baseEvent);
        return applyPlugins(Plugin.Type.After, baseEvent);
    }

    public final void applyClosure(@NotNull Function1<? super Plugin, Unit> closure) {
        Intrinsics.checkNotNullParameter(closure, "closure");
        Iterator it = this.plugins.entrySet().iterator();
        while (it.hasNext()) {
            ((Mediator) ((Map.Entry) it.next()).getValue()).applyClosure(closure);
        }
    }

    @Nullable
    public final BaseEvent applyPlugins(@NotNull Plugin.Type type, @Nullable BaseEvent event) {
        Intrinsics.checkNotNullParameter(type, "type");
        return applyPlugins((Mediator) this.plugins.get(type), event);
    }

    @Nullable
    public final BaseEvent applyPlugins(@Nullable Mediator mediator, @Nullable BaseEvent event) {
        if (event != null) {
            return mediator != null ? mediator.execute(event) : null;
        }
        return event;
    }

    public final void add(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        try {
            plugin.setup(getAnalytics());
        } catch (Throwable th) {
            ErrorsKt.reportErrorWithMetrics(getAnalytics(), th, "Caught Exception while setting up plugin " + plugin, Telemetry.INTEGRATION_ERROR_METRIC, ExceptionsKt.stackTraceToString(th), new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Timeline.add.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Map map) {
                    Intrinsics.checkNotNullParameter(map, "it");
                    map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.toString());
                    Plugin plugin2 = plugin;
                    if ((plugin2 instanceof DestinationPlugin) && !Intrinsics.areEqual(((DestinationPlugin) plugin2).getKey(), "")) {
                        map.put("plugin", plugin.getType() + '-' + ((DestinationPlugin) plugin).getKey());
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(plugin.getType());
                        sb.append('-');
                        sb.append(plugin.getClass());
                        map.put("plugin", sb.toString());
                    }
                    map.put("writekey", this.getAnalytics().getConfiguration().getWriteKey());
                    map.put("message", "Exception executing plugin");
                }
            });
        }
        Telemetry.INSTANCE.increment(Telemetry.INTEGRATION_METRIC, new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Timeline.add.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Map map) {
                Intrinsics.checkNotNullParameter(map, "it");
                map.put("message", "added");
                Plugin plugin2 = plugin;
                if ((plugin2 instanceof DestinationPlugin) && !Intrinsics.areEqual(((DestinationPlugin) plugin2).getKey(), "")) {
                    map.put("plugin", plugin.getType() + '-' + ((DestinationPlugin) plugin).getKey());
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(plugin.getType());
                sb.append('-');
                sb.append(plugin.getClass());
                map.put("plugin", sb.toString());
            }
        });
        Mediator mediator = (Mediator) this.plugins.get(plugin.getType());
        if (mediator != null) {
            mediator.add(plugin);
        }
        Analytics analytics = getAnalytics();
        BuildersKt.launch$default(analytics.getAnalyticsScope(), analytics.getAnalyticsDispatcher(), (CoroutineStart) null, new Timeline$add$3$1(analytics, plugin, null), 2, (Object) null);
    }

    public final void remove(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Iterator it = this.plugins.entrySet().iterator();
        while (it.hasNext()) {
            ((Mediator) ((Map.Entry) it.next()).getValue()).remove(plugin);
            Telemetry.INSTANCE.increment(Telemetry.INTEGRATION_METRIC, new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Timeline$remove$1$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Map map) {
                    Intrinsics.checkNotNullParameter(map, "it");
                    map.put("message", "removed");
                    Plugin plugin2 = plugin;
                    if ((plugin2 instanceof DestinationPlugin) && !Intrinsics.areEqual(((DestinationPlugin) plugin2).getKey(), "")) {
                        map.put("plugin", plugin.getType() + '-' + ((DestinationPlugin) plugin).getKey());
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(plugin.getType());
                    sb.append('-');
                    sb.append(plugin.getClass());
                    map.put("plugin", sb.toString());
                }
            });
        }
    }

    @Nullable
    public final <T extends Plugin> T find(@NotNull KClass<T> pluginClass) {
        Intrinsics.checkNotNullParameter(pluginClass, "pluginClass");
        Iterator it = this.plugins.entrySet().iterator();
        while (it.hasNext()) {
            T t = (T) ((Mediator) ((Map.Entry) it.next()).getValue()).find(pluginClass);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    @Nullable
    public final DestinationPlugin find(@NotNull String destination) {
        Plugin plugin;
        CopyOnWriteArrayList<Plugin> plugins$core;
        Object next;
        Intrinsics.checkNotNullParameter(destination, "destination");
        Mediator mediator = (Mediator) this.plugins.get(Plugin.Type.Destination);
        if (mediator == null || (plugins$core = mediator.getPlugins$core()) == null) {
            plugin = null;
        } else {
            Iterator<T> it = plugins$core.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Plugin plugin2 = (Plugin) next;
                if ((plugin2 instanceof DestinationPlugin) && Intrinsics.areEqual(((DestinationPlugin) plugin2).getKey(), destination)) {
                    break;
                }
            }
            plugin = (Plugin) next;
        }
        if (plugin instanceof DestinationPlugin) {
            return (DestinationPlugin) plugin;
        }
        return null;
    }

    @NotNull
    public final <T extends Plugin> List<T> findAll(@NotNull KClass<T> pluginClass) {
        Intrinsics.checkNotNullParameter(pluginClass, "pluginClass");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.plugins.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((Mediator) ((Map.Entry) it.next()).getValue()).findAll(pluginClass));
        }
        return arrayList;
    }
}
