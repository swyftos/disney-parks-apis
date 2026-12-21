package com.amplitude.eventbridge;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/amplitude/eventbridge/EventBridgeContainer;", "", "()V", "eventBridge", "Lcom/amplitude/eventbridge/EventBridge;", "getEventBridge", "()Lcom/amplitude/eventbridge/EventBridge;", "Companion", "event-bridge"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EventBridgeContainer {
    private final EventBridge eventBridge = new EventBridgeImpl();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Object instancesLock = new Object();
    private static final Map instances = new LinkedHashMap();

    @JvmStatic
    @NotNull
    public static final EventBridgeContainer getInstance(@NotNull String str) {
        return INSTANCE.getInstance(str);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0005H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amplitude/eventbridge/EventBridgeContainer$Companion;", "", "()V", "instances", "", "", "Lcom/amplitude/eventbridge/EventBridgeContainer;", "instancesLock", "getInstance", "instanceName", "event-bridge"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventBridgeContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventBridgeContainer.kt\ncom/amplitude/eventbridge/EventBridgeContainer$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,25:1\n361#2,7:26\n*S KotlinDebug\n*F\n+ 1 EventBridgeContainer.kt\ncom/amplitude/eventbridge/EventBridgeContainer$Companion\n*L\n16#1:26,7\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final EventBridgeContainer getInstance(@NotNull String instanceName) {
            EventBridgeContainer eventBridgeContainer;
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            synchronized (EventBridgeContainer.instancesLock) {
                try {
                    Map map = EventBridgeContainer.instances;
                    Object eventBridgeContainer2 = map.get(instanceName);
                    if (eventBridgeContainer2 == null) {
                        eventBridgeContainer2 = new EventBridgeContainer();
                        map.put(instanceName, eventBridgeContainer2);
                    }
                    eventBridgeContainer = (EventBridgeContainer) eventBridgeContainer2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eventBridgeContainer;
        }
    }

    @NotNull
    public final EventBridge getEventBridge() {
        return this.eventBridge;
    }
}
