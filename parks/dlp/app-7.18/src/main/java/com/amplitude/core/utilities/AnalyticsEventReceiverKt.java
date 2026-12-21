package com.amplitude.core.utilities;

import com.amplitude.core.events.BaseEvent;
import com.amplitude.eventbridge.Event;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toBaseEvent", "Lcom/amplitude/core/events/BaseEvent;", "Lcom/amplitude/eventbridge/Event;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsEventReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsEventReceiver.kt\ncom/amplitude/core/utilities/AnalyticsEventReceiverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class AnalyticsEventReceiverKt {
    @NotNull
    public static final BaseEvent toBaseEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        BaseEvent baseEvent = new BaseEvent();
        baseEvent.setEventType(event.getEventType());
        Map<String, Object> eventProperties = event.getEventProperties();
        baseEvent.setEventProperties(eventProperties != null ? MapsKt.toMutableMap(eventProperties) : null);
        Map<String, Object> userProperties = event.getUserProperties();
        baseEvent.setUserProperties(userProperties != null ? MapsKt.toMutableMap(userProperties) : null);
        Map<String, Object> groups = event.getGroups();
        baseEvent.setGroups(groups != null ? MapsKt.toMutableMap(groups) : null);
        Map<String, Object> groupProperties = event.getGroupProperties();
        baseEvent.setGroupProperties(groupProperties != null ? MapsKt.toMutableMap(groupProperties) : null);
        return baseEvent;
    }
}
