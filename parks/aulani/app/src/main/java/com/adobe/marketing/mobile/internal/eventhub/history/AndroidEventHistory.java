package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.MapUtilsKt;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AndroidEventHistory.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J9\u0010\u0015\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0019J3\u0010\u001a\u001a\u00020\r\"\u0004\b\u0000\u0010\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u0002H\u001b2\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u001fJ \u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "()V", "androidEventHistoryDatabase", "Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "deleteEvents", "", "eventHistoryRequests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "callback", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "getEvents", "enforceOrder", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "notifyHandler", "T", "handler", "value", "dbError", "(Lcom/adobe/marketing/mobile/AdobeCallbackWithError;Ljava/lang/Object;Z)V", "recordEvent", "event", "Lcom/adobe/marketing/mobile/Event;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AndroidEventHistory implements EventHistory {
    private static final String LOG_TAG = "AndroidEventHistory";
    private final AndroidEventHistoryDatabase androidEventHistoryDatabase = new AndroidEventHistoryDatabase();

    /* JADX INFO: renamed from: executor$delegate, reason: from kotlin metadata */
    private final Lazy executor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$executor$2
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });

    private final ExecutorService getExecutor() {
        return (ExecutorService) this.executor.getValue();
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public void recordEvent(final Event event, final AdobeCallbackWithError<Boolean> callback) {
        Intrinsics.checkNotNullParameter(event, "event");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.recordEvent$lambda$0(event, this, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordEvent$lambda$0(Event event, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        long jConvertMapToFnv1aHash = MapUtilsKt.convertMapToFnv1aHash(event.getEventData(), event.getMask());
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "%s hash(" + jConvertMapToFnv1aHash + ") for Event(" + event.getUniqueIdentifier() + ')', jConvertMapToFnv1aHash == 0 ? "Not Recording" : "Recording");
        boolean zInsert = jConvertMapToFnv1aHash != 0 ? androidEventHistory.androidEventHistoryDatabase.insert(jConvertMapToFnv1aHash, event.getTimestamp()) : false;
        androidEventHistory.notifyHandler(adobeCallbackWithError, Boolean.valueOf(zInsert), !zInsert);
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public void getEvents(final EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, final AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.getEvents$lambda$2(eventHistoryRequests, this, callback, enforceOrder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvents$lambda$2(EventHistoryRequest[] eventHistoryRequestArr, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError, boolean z) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "$eventHistoryRequests");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$callback");
        ArrayList arrayList = new ArrayList();
        Long l = null;
        boolean z2 = false;
        int i = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            i++;
            long maskAsDecimalHash = eventHistoryRequest.getMaskAsDecimalHash();
            long jAdjustedFromDate = z ? AndroidEventHistoryKt.adjustedFromDate(eventHistoryRequest, l) : eventHistoryRequest.getFromDate();
            EventHistoryResult eventHistoryResultQuery = androidEventHistory.androidEventHistoryDatabase.query(maskAsDecimalHash, jAdjustedFromDate, AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            Log.trace(CoreConstants.LOG_TAG, LOG_TAG, "EventHistoryRequest[%d] - (%d of %d) for hash(%d) from %d to %d with enforceOrder (%s) returned %d events", Integer.valueOf(eventHistoryRequestArr.hashCode()), Integer.valueOf(i), Integer.valueOf(eventHistoryRequestArr.length), Long.valueOf(maskAsDecimalHash), Long.valueOf(jAdjustedFromDate), Long.valueOf(AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest)), z ? "true" : "false", Integer.valueOf(eventHistoryResultQuery.count));
            if (z) {
                if (eventHistoryResultQuery.count == -1) {
                    z2 = true;
                }
                l = eventHistoryResultQuery.oldestOccurrence;
            }
            arrayList.add(eventHistoryResultQuery);
        }
        androidEventHistory.notifyHandler(adobeCallbackWithError, arrayList.toArray(new EventHistoryResult[0]), z2);
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public void deleteEvents(final EventHistoryRequest[] eventHistoryRequests, final AdobeCallbackWithError<Integer> callback) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.deleteEvents$lambda$4(eventHistoryRequests, this, callback, booleanRef);
            }
        });
    }

    private final <T> void notifyHandler(AdobeCallbackWithError<T> handler, T value, boolean dbError) {
        try {
            if (dbError) {
                if (handler != null) {
                    handler.fail(AdobeError.DATABASE_ERROR);
                }
            } else if (handler != null) {
                handler.call(value);
            }
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Exception executing event history AdobeCallbackWithError " + e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteEvents$lambda$4(EventHistoryRequest[] eventHistoryRequestArr, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError, Ref.BooleanRef booleanRef) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "$eventHistoryRequests");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        Intrinsics.checkNotNullParameter(booleanRef, "$dbError");
        int i = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            int iDelete = androidEventHistory.androidEventHistoryDatabase.delete(eventHistoryRequest.getMaskAsDecimalHash(), eventHistoryRequest.getFromDate(), AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            if (iDelete == -1) {
                booleanRef.element = true;
            } else {
                i += iDelete;
            }
        }
        androidEventHistory.notifyHandler(adobeCallbackWithError, Integer.valueOf(i), booleanRef.element);
    }
}
