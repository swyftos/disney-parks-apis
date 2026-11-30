package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EventListenerContainer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionListenerContainer;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventListenerContainer;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "", "eventSource", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionEventListener;)V", "getEventSource", "()Ljava/lang/String;", "getEventType", "getListener", "()Lcom/adobe/marketing/mobile/ExtensionEventListener;", "notify", "", "event", "Lcom/adobe/marketing/mobile/Event;", "shouldNotify", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtensionListenerContainer extends EventListenerContainer {
    private final String eventSource;
    private final String eventType;
    private final ExtensionEventListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionListenerContainer(String eventType, String eventSource, ExtensionEventListener listener) {
        super(null);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eventType = eventType;
        this.eventSource = eventSource;
        this.listener = listener;
    }

    public final String getEventSource() {
        return this.eventSource;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final ExtensionEventListener getListener() {
        return this.listener;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.EventListenerContainer
    public boolean shouldNotify(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getResponseID() != null) {
            return Intrinsics.areEqual(this.eventType, EventType.WILDCARD) && Intrinsics.areEqual(this.eventSource, EventSource.WILDCARD);
        }
        return (StringsKt.equals(this.eventType, event.getType(), true) && StringsKt.equals(this.eventSource, event.getSource(), true)) || (Intrinsics.areEqual(this.eventType, EventType.WILDCARD) && Intrinsics.areEqual(this.eventSource, EventSource.WILDCARD));
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.EventListenerContainer
    public void notify(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.listener.hear(event);
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "ExtensionListenerContainer", "Exception thrown for EventId " + event.getUniqueIdentifier() + ". " + e, new Object[0]);
        }
    }
}
