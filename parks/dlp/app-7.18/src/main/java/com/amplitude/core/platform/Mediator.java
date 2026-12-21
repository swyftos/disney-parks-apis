package com.amplitude.core.platform;

import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.GroupIdentifyEvent;
import com.amplitude.core.events.IdentifyEvent;
import com.amplitude.core.events.RevenueEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amplitude/core/platform/Mediator;", "", "plugins", "", "Lcom/amplitude/core/platform/Plugin;", "(Ljava/util/List;)V", "getPlugins$core", "()Ljava/util/List;", "add", "", "plugin", "applyClosure", "", "closure", "Lkotlin/Function1;", "execute", "Lcom/amplitude/core/events/BaseEvent;", DatabaseConstants.EVENT_FIELD, "remove", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mediator.kt\ncom/amplitude/core/platform/Mediator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n1855#2,2:65\n*S KotlinDebug\n*F\n+ 1 Mediator.kt\ncom/amplitude/core/platform/Mediator\n*L\n20#1:63,2\n57#1:65,2\n*E\n"})
public final class Mediator {
    private final List plugins;

    public Mediator(@NotNull List<Plugin> list) {
        Intrinsics.checkNotNullParameter(list, "plugins");
        this.plugins = list;
    }

    @NotNull
    public final List<Plugin> getPlugins$core() {
        return this.plugins;
    }

    public final boolean add(@NotNull Plugin plugin) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        synchronized (this.plugins) {
            zAdd = this.plugins.add(plugin);
        }
        return zAdd;
    }

    public final boolean remove(@NotNull final Plugin plugin) {
        boolean zRemoveAll;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        synchronized (this.plugins) {
            zRemoveAll = CollectionsKt.removeAll(this.plugins, new Function1() { // from class: com.amplitude.core.platform.Mediator$remove$1$1
                {
                    super(1);
                }

                public final Boolean invoke(Plugin plugin2) {
                    Intrinsics.checkNotNullParameter(plugin2, "it");
                    return Boolean.valueOf(plugin2 == plugin);
                }
            });
        }
        return zRemoveAll;
    }

    @Nullable
    public final BaseEvent execute(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        synchronized (this.plugins) {
            for (Plugin plugin : this.plugins) {
                if (event != null) {
                    if (plugin instanceof DestinationPlugin) {
                        try {
                            ((DestinationPlugin) plugin).process(event);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else if (plugin instanceof EventPlugin) {
                        event = plugin.execute(event);
                        if (event instanceof IdentifyEvent) {
                            Intrinsics.checkNotNull(event, "null cannot be cast to non-null type com.amplitude.core.events.IdentifyEvent");
                            event = ((EventPlugin) plugin).identify((IdentifyEvent) event);
                        } else if (event instanceof GroupIdentifyEvent) {
                            Intrinsics.checkNotNull(event, "null cannot be cast to non-null type com.amplitude.core.events.GroupIdentifyEvent");
                            event = ((EventPlugin) plugin).groupIdentify((GroupIdentifyEvent) event);
                        } else if (event instanceof RevenueEvent) {
                            Intrinsics.checkNotNull(event, "null cannot be cast to non-null type com.amplitude.core.events.RevenueEvent");
                            event = ((EventPlugin) plugin).revenue((RevenueEvent) event);
                        } else if (event != null) {
                            Intrinsics.checkNotNull(event, "null cannot be cast to non-null type com.amplitude.core.events.BaseEvent");
                            event = ((EventPlugin) plugin).track(event);
                        }
                    } else {
                        event = plugin.execute(event);
                    }
                }
            }
        }
        return event;
    }

    public final void applyClosure(@NotNull Function1<? super Plugin, Unit> closure) {
        Intrinsics.checkNotNullParameter(closure, "closure");
        synchronized (this.plugins) {
            try {
                Iterator it = this.plugins.iterator();
                while (it.hasNext()) {
                    closure.invoke((Plugin) it.next());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
