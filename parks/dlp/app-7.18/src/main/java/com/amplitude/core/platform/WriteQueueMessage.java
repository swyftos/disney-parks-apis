package com.amplitude.core.platform;

import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.events.BaseEvent;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amplitude/core/platform/WriteQueueMessage;", "", LiveUpdateRequest.TYPE, "Lcom/amplitude/core/platform/WriteQueueMessageType;", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/core/events/BaseEvent;", "(Lcom/amplitude/core/platform/WriteQueueMessageType;Lcom/amplitude/core/events/BaseEvent;)V", "getEvent", "()Lcom/amplitude/core/events/BaseEvent;", "getType", "()Lcom/amplitude/core/platform/WriteQueueMessageType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class WriteQueueMessage {
    private final BaseEvent event;
    private final WriteQueueMessageType type;

    public static /* synthetic */ WriteQueueMessage copy$default(WriteQueueMessage writeQueueMessage, WriteQueueMessageType writeQueueMessageType, BaseEvent baseEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            writeQueueMessageType = writeQueueMessage.type;
        }
        if ((i & 2) != 0) {
            baseEvent = writeQueueMessage.event;
        }
        return writeQueueMessage.copy(writeQueueMessageType, baseEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WriteQueueMessageType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BaseEvent getEvent() {
        return this.event;
    }

    @NotNull
    public final WriteQueueMessage copy(@NotNull WriteQueueMessageType type, @Nullable BaseEvent event) {
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        return new WriteQueueMessage(type, event);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WriteQueueMessage)) {
            return false;
        }
        WriteQueueMessage writeQueueMessage = (WriteQueueMessage) other;
        return this.type == writeQueueMessage.type && Intrinsics.areEqual(this.event, writeQueueMessage.event);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        BaseEvent baseEvent = this.event;
        return iHashCode + (baseEvent == null ? 0 : baseEvent.hashCode());
    }

    @NotNull
    public String toString() {
        return "WriteQueueMessage(type=" + this.type + ", event=" + this.event + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public WriteQueueMessage(@NotNull WriteQueueMessageType writeQueueMessageType, @Nullable BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(writeQueueMessageType, LiveUpdateRequest.TYPE);
        this.type = writeQueueMessageType;
        this.event = baseEvent;
    }

    @NotNull
    public final WriteQueueMessageType getType() {
        return this.type;
    }

    @Nullable
    public final BaseEvent getEvent() {
        return this.event;
    }
}
