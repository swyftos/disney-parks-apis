package com.amplitude.eventbridge;

import com.amplitude.android.migration.DatabaseConstants;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amplitude/eventbridge/EventBridgeChannel;", "", "channel", "Lcom/amplitude/eventbridge/EventChannel;", "(Lcom/amplitude/eventbridge/EventChannel;)V", "lock", "queue", "Ljava/util/concurrent/ArrayBlockingQueue;", "Lcom/amplitude/eventbridge/Event;", "receiver", "Lcom/amplitude/eventbridge/EventReceiver;", "sendEvent", "", DatabaseConstants.EVENT_FIELD, "setEventReceiver", "Companion", "event-bridge"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventBridge.kt\ncom/amplitude/eventbridge/EventBridgeChannel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1855#2,2:84\n*S KotlinDebug\n*F\n+ 1 EventBridge.kt\ncom/amplitude/eventbridge/EventBridgeChannel\n*L\n78#1:84,2\n*E\n"})
public final class EventBridgeChannel {
    public static final int QUEUE_CAPACITY = 512;
    private final EventChannel channel;
    private final Object lock;
    private final ArrayBlockingQueue queue;
    private EventReceiver receiver;

    public EventBridgeChannel(@NotNull EventChannel eventChannel) {
        Intrinsics.checkNotNullParameter(eventChannel, "channel");
        this.channel = eventChannel;
        this.lock = new Object();
        this.queue = new ArrayBlockingQueue(512);
    }

    public final void sendEvent(@NotNull Event event) {
        EventReceiver eventReceiver;
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        synchronized (this.lock) {
            try {
                if (this.receiver == null) {
                    this.queue.offer(event);
                }
                eventReceiver = this.receiver;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eventReceiver != null) {
            eventReceiver.receive(this.channel, event);
        }
    }

    public final void setEventReceiver(@Nullable EventReceiver receiver) {
        synchronized (this.lock) {
            if (this.receiver != null) {
                return;
            }
            this.receiver = receiver;
            ArrayList<Event> arrayList = new ArrayList();
            this.queue.drainTo(arrayList);
            for (Event event : arrayList) {
                if (receiver != null) {
                    receiver.receive(this.channel, event);
                }
            }
        }
    }
}
