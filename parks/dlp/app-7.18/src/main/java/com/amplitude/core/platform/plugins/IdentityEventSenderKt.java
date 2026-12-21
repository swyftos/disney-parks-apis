package com.amplitude.core.platform.plugins;

import com.amplitude.core.events.BaseEvent;
import com.amplitude.eventbridge.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toBridgeEvent", "Lcom/amplitude/eventbridge/Event;", "Lcom/amplitude/core/events/BaseEvent;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IdentityEventSenderKt {
    @NotNull
    public static final Event toBridgeEvent(@NotNull BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "<this>");
        return new Event(baseEvent.getEventType(), baseEvent.getEventProperties(), baseEvent.getUserProperties(), baseEvent.getGroups(), baseEvent.getGroupProperties());
    }
}
