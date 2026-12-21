package com.amplitude.android;

import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.events.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amplitude/android/EventQueueMessage;", "", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/core/events/BaseEvent;", "(Lcom/amplitude/core/events/BaseEvent;)V", "getEvent", "()Lcom/amplitude/core/events/BaseEvent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EventQueueMessage {
    private final BaseEvent event;

    public static /* synthetic */ EventQueueMessage copy$default(EventQueueMessage eventQueueMessage, BaseEvent baseEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            baseEvent = eventQueueMessage.event;
        }
        return eventQueueMessage.copy(baseEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BaseEvent getEvent() {
        return this.event;
    }

    @NotNull
    public final EventQueueMessage copy(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        return new EventQueueMessage(event);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EventQueueMessage) && Intrinsics.areEqual(this.event, ((EventQueueMessage) other).event);
    }

    public int hashCode() {
        return this.event.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventQueueMessage(event=" + this.event + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public EventQueueMessage(@NotNull BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, DatabaseConstants.EVENT_FIELD);
        this.event = baseEvent;
    }

    @NotNull
    public final BaseEvent getEvent() {
        return this.event;
    }
}
