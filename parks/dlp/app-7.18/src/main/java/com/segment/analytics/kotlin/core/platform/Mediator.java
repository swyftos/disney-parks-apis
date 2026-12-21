package com.segment.analytics.kotlin.core.platform;

import com.google.firebase.messaging.Constants;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.ErrorsKt;
import com.segment.analytics.kotlin.core.Telemetry;
import com.segment.analytics.kotlin.core.platform.plugins.logger.LogKind;
import com.segment.analytics.kotlin.core.platform.plugins.logger.SegmentLogKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004J\u001a\u0010\f\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010J%\u0010\u0012\u001a\u0004\u0018\u0001H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0015¢\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0018\"\b\b\u0000\u0010\u0013*\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0015J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u001a"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/Mediator;", "", "plugins", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/segment/analytics/kotlin/core/platform/Plugin;", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "getPlugins$core", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setPlugins$core", "add", "", "plugin", "applyClosure", "closure", "Lkotlin/Function1;", "execute", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "event", "find", "T", "pluginClass", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/segment/analytics/kotlin/core/platform/Plugin;", "findAll", "", "remove", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mediator.kt\ncom/segment/analytics/kotlin/core/platform/Mediator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1855#2,2:111\n1855#2,2:113\n1855#2,2:115\n766#2:117\n857#2,2:118\n*S KotlinDebug\n*F\n+ 1 Mediator.kt\ncom/segment/analytics/kotlin/core/platform/Mediator\n*L\n34#1:111,2\n76#1:113,2\n98#1:115,2\n107#1:117\n107#1:118,2\n*E\n"})
public final class Mediator {
    private CopyOnWriteArrayList plugins;

    /* JADX WARN: Illegal instructions before constructor call */
    public Mediator() {
        CopyOnWriteArrayList copyOnWriteArrayList = null;
        this(copyOnWriteArrayList, 1, copyOnWriteArrayList);
    }

    public Mediator(@NotNull CopyOnWriteArrayList<Plugin> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "plugins");
        this.plugins = copyOnWriteArrayList;
    }

    public /* synthetic */ Mediator(CopyOnWriteArrayList copyOnWriteArrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList);
    }

    @NotNull
    public final CopyOnWriteArrayList<Plugin> getPlugins$core() {
        return this.plugins;
    }

    public final void setPlugins$core(@NotNull CopyOnWriteArrayList<Plugin> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.plugins = copyOnWriteArrayList;
    }

    public final void add(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.plugins.add(plugin);
    }

    public final void remove(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.plugins.removeAll(SetsKt.setOf(plugin));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final BaseEvent execute(@NotNull final BaseEvent event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        for (final Plugin plugin : this.plugins) {
            if (event != null) {
                BaseEvent baseEventCopy = event.copy();
                try {
                    Telemetry.INSTANCE.increment(Telemetry.INTEGRATION_METRIC, new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Mediator$execute$1$1$1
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
                            map.put("message", "event-" + event.getType());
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
                    if (plugin instanceof DestinationPlugin) {
                        plugin.execute(baseEventCopy);
                    } else {
                        event = plugin.execute(baseEventCopy);
                    }
                } catch (Throwable th) {
                    SegmentLogKt.segmentLog(Analytics.INSTANCE, "Skipping plugin due to Exception: " + plugin, LogKind.WARNING);
                    ErrorsKt.reportErrorWithMetrics(null, th, "Caught Exception in plugin", Telemetry.INTEGRATION_ERROR_METRIC, ExceptionsKt.stackTraceToString(th), new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Mediator$execute$1$1$2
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
                            map.put("writekey", plugin.getAnalytics().getConfiguration().getWriteKey());
                            map.put("message", "Exception executing plugin");
                            String string = th.getStackTrace()[0].toString();
                            Intrinsics.checkNotNullExpressionValue(string, "t.stackTrace[0].toString()");
                            map.put("caller", string);
                        }
                    });
                }
            }
        }
        return event;
    }

    public final void applyClosure(@NotNull Function1<? super Plugin, Unit> closure) {
        Intrinsics.checkNotNullParameter(closure, "closure");
        for (final Plugin plugin : this.plugins) {
            try {
                Intrinsics.checkNotNullExpressionValue(plugin, "plugin");
                closure.invoke(plugin);
            } catch (Throwable th) {
                ErrorsKt.reportErrorWithMetrics(null, th, "Caught Exception applying closure to plugin: " + plugin, Telemetry.INTEGRATION_ERROR_METRIC, ExceptionsKt.stackTraceToString(th), new Function1() { // from class: com.segment.analytics.kotlin.core.platform.Mediator$applyClosure$1$1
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
                        map.put("writekey", plugin.getAnalytics().getConfiguration().getWriteKey());
                        map.put("message", "Exception executing plugin");
                        String string = th.getStackTrace()[0].toString();
                        Intrinsics.checkNotNullExpressionValue(string, "t.stackTrace[0].toString()");
                        map.put("caller", string);
                    }
                });
            }
        }
    }

    @Nullable
    public final <T extends Plugin> T find(@NotNull KClass<T> pluginClass) {
        Intrinsics.checkNotNullParameter(pluginClass, "pluginClass");
        for (T t : this.plugins) {
            if (pluginClass.isInstance(t)) {
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.segment.analytics.kotlin.core.platform.Mediator.find$lambda$3");
                return t;
            }
        }
        return null;
    }

    @NotNull
    public final <T extends Plugin> List<T> findAll(@NotNull KClass<T> pluginClass) {
        Intrinsics.checkNotNullParameter(pluginClass, "pluginClass");
        CopyOnWriteArrayList copyOnWriteArrayList = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (pluginClass.isInstance((Plugin) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
