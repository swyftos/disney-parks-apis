package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.history.EventHistory;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EventHub.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lcom/adobe/marketing/mobile/Event;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$dispatchJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,922:1\n1855#2,2:923\n1855#2,2:925\n*S KotlinDebug\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$dispatchJob$1\n*L\n130#1:923,2\n123#1:925,2\n*E\n"})
final class EventHub$dispatchJob$1 implements SerialWorkDispatcher.WorkHandler<Event> {
    final /* synthetic */ EventHub this$0;

    EventHub$dispatchJob$1(EventHub eventHub) {
        this.this$0 = eventHub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, com.adobe.marketing.mobile.Event] */
    @Override // com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkHandler
    public final boolean doWork(Event event) {
        EventHistory eventHistory;
        Intrinsics.checkNotNullParameter(event, "event");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = event;
        Iterator it = this.this$0.eventPreprocessors.iterator();
        while (it.hasNext()) {
            objectRef.element = ((EventPreprocessor) it.next()).process((Event) objectRef.element);
        }
        if (((Event) objectRef.element).getResponseID() != null) {
            final Collection collectionFilterRemove = EventHubKt.filterRemove(this.this$0.getResponseEventListeners$core_phoneRelease(), new Function1<ResponseListenerContainer, Boolean>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$dispatchJob$1$doWork$matchingResponseListeners$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(ResponseListenerContainer responseListenerContainer) {
                    boolean z = false;
                    if (responseListenerContainer.shouldNotify(objectRef.element)) {
                        ScheduledFuture<Unit> timeoutTask = responseListenerContainer.getTimeoutTask();
                        if (timeoutTask != null) {
                            timeoutTask.cancel(false);
                        }
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            });
            this.this$0.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$dispatchJob$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EventHub$dispatchJob$1.doWork$lambda$1(collectionFilterRemove, objectRef);
                }
            });
        }
        Collection collectionValues = this.this$0.registeredExtensions.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredExtensions.values");
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((ExtensionContainer) it2.next()).getEventProcessor().offer(objectRef.element);
        }
        if (Log.getLogLevel().compareTo(LoggingMode.DEBUG) >= 0) {
            Log.debug(CoreConstants.LOG_TAG, "EventHub", "Dispatched Event #" + this.this$0.getEventNumber(event) + " to extensions after processing rules - (" + objectRef.element + ')', new Object[0]);
        }
        if (((Event) objectRef.element).getMask() == null || (eventHistory = this.this$0.getEventHistory()) == null) {
            return true;
        }
        eventHistory.recordEvent((Event) objectRef.element, new EventHistoryResultHandler() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$dispatchJob$1$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.EventHistoryResultHandler
            public final void call(Object obj) {
                EventHub$dispatchJob$1.doWork$lambda$4$lambda$3(objectRef, (Boolean) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void doWork$lambda$1(Collection matchingResponseListeners, Ref.ObjectRef processedEvent) {
        Intrinsics.checkNotNullParameter(matchingResponseListeners, "$matchingResponseListeners");
        Intrinsics.checkNotNullParameter(processedEvent, "$processedEvent");
        Iterator it = matchingResponseListeners.iterator();
        while (it.hasNext()) {
            ((ResponseListenerContainer) it.next()).notify((Event) processedEvent.element);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void doWork$lambda$4$lambda$3(Ref.ObjectRef processedEvent, Boolean bool) {
        Intrinsics.checkNotNullParameter(processedEvent, "$processedEvent");
        if (bool.booleanValue()) {
            return;
        }
        Log.debug(CoreConstants.LOG_TAG, "EventHub", "Failed to insert Event(" + ((Event) processedEvent.element).getUniqueIdentifier() + ") into EventHistory database", new Object[0]);
    }
}
