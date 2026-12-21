package com.adobe.marketing.mobile.internal.eventhub;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EventListenerContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionListenerContainer;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventListenerContainer;", "eventType", "", "eventSource", "listener", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionEventListener;)V", "getEventSource", "()Ljava/lang/String;", "getEventType", "getListener", "()Lcom/adobe/marketing/mobile/ExtensionEventListener;", "notify", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "shouldNotify", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtensionListenerContainer extends EventListenerContainer {
    private final String eventSource;
    private final String eventType;
    private final ExtensionEventListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionListenerContainer(String str, String str2, ExtensionEventListener extensionEventListener) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "eventType");
        Intrinsics.checkNotNullParameter(str2, "eventSource");
        Intrinsics.checkNotNullParameter(extensionEventListener, "listener");
        this.eventType = str;
        this.eventSource = str2;
        this.listener = extensionEventListener;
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
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.getResponseID() != null) {
            return Intrinsics.areEqual(this.eventType, EventType.WILDCARD) && Intrinsics.areEqual(this.eventSource, EventSource.WILDCARD);
        }
        return (StringsKt.equals(this.eventType, event.getType(), true) && StringsKt.equals(this.eventSource, event.getSource(), true)) || (Intrinsics.areEqual(this.eventType, EventType.WILDCARD) && Intrinsics.areEqual(this.eventSource, EventSource.WILDCARD));
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.EventListenerContainer
    public void notify(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            this.listener.hear(event);
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "ExtensionListenerContainer", "Exception thrown for EventId " + event.getUniqueIdentifier() + ". " + e, new Object[0]);
        }
    }
}
