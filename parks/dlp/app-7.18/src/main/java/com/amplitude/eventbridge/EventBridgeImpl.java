package com.amplitude.eventbridge;

import com.amplitude.android.migration.DatabaseConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amplitude/eventbridge/EventBridgeImpl;", "Lcom/amplitude/eventbridge/EventBridge;", "()V", "channels", "", "Lcom/amplitude/eventbridge/EventChannel;", "Lcom/amplitude/eventbridge/EventBridgeChannel;", "lock", "", "sendEvent", "", "channel", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/eventbridge/Event;", "setEventReceiver", "receiver", "Lcom/amplitude/eventbridge/EventReceiver;", "event-bridge"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventBridge.kt\ncom/amplitude/eventbridge/EventBridgeImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,83:1\n361#2,7:84\n361#2,7:91\n*S KotlinDebug\n*F\n+ 1 EventBridge.kt\ncom/amplitude/eventbridge/EventBridgeImpl\n*L\n35#1:84,7\n43#1:91,7\n*E\n"})
public final class EventBridgeImpl implements EventBridge {
    private final Object lock = new Object();
    private final Map channels = new LinkedHashMap();

    @Override // com.amplitude.eventbridge.EventBridge
    public void sendEvent(@NotNull EventChannel channel, @NotNull Event event) {
        EventBridgeChannel eventBridgeChannel;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        synchronized (this.lock) {
            try {
                Map map = this.channels;
                Object eventBridgeChannel2 = map.get(channel);
                if (eventBridgeChannel2 == null) {
                    eventBridgeChannel2 = new EventBridgeChannel(channel);
                    map.put(channel, eventBridgeChannel2);
                }
                eventBridgeChannel = (EventBridgeChannel) eventBridgeChannel2;
            } catch (Throwable th) {
                throw th;
            }
        }
        eventBridgeChannel.sendEvent(event);
    }

    @Override // com.amplitude.eventbridge.EventBridge
    public void setEventReceiver(@NotNull EventChannel channel, @NotNull EventReceiver receiver) {
        EventBridgeChannel eventBridgeChannel;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        synchronized (this.lock) {
            try {
                Map map = this.channels;
                Object eventBridgeChannel2 = map.get(channel);
                if (eventBridgeChannel2 == null) {
                    eventBridgeChannel2 = new EventBridgeChannel(channel);
                    map.put(channel, eventBridgeChannel2);
                }
                eventBridgeChannel = (EventBridgeChannel) eventBridgeChannel2;
            } catch (Throwable th) {
                throw th;
            }
        }
        eventBridgeChannel.setEventReceiver(receiver);
    }
}
