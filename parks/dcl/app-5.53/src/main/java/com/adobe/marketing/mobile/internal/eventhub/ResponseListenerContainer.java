package com.adobe.marketing.mobile.internal.eventhub;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.concurrent.ScheduledFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventListenerContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\tH\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/ResponseListenerContainer;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventListenerContainer;", "triggerEventId", "", "timeoutTask", "Ljava/util/concurrent/ScheduledFuture;", "", "listener", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "Lcom/adobe/marketing/mobile/Event;", "(Ljava/lang/String;Ljava/util/concurrent/ScheduledFuture;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "getListener", "()Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "getTimeoutTask", "()Ljava/util/concurrent/ScheduledFuture;", "getTriggerEventId", "()Ljava/lang/String;", "notify", TextModalViewModel.CODE_POINT_EVENT, "shouldNotify", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResponseListenerContainer extends EventListenerContainer {
    private final AdobeCallbackWithError<Event> listener;
    private final ScheduledFuture<Unit> timeoutTask;
    private final String triggerEventId;

    public final String getTriggerEventId() {
        return this.triggerEventId;
    }

    public final ScheduledFuture<Unit> getTimeoutTask() {
        return this.timeoutTask;
    }

    public final AdobeCallbackWithError<Event> getListener() {
        return this.listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseListenerContainer(String str, ScheduledFuture<Unit> scheduledFuture, AdobeCallbackWithError<Event> adobeCallbackWithError) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "triggerEventId");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "listener");
        this.triggerEventId = str;
        this.timeoutTask = scheduledFuture;
        this.listener = adobeCallbackWithError;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.EventListenerContainer
    public boolean shouldNotify(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        return Intrinsics.areEqual(event.getResponseID(), this.triggerEventId);
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.EventListenerContainer
    public void notify(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            this.listener.call(event);
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "ResponseListenerContainer", "Exception thrown for EventId " + event.getUniqueIdentifier() + ". " + e, new Object[0]);
        }
    }
}
