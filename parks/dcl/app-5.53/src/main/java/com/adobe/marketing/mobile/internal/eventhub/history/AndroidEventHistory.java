package com.adobe.marketing.mobile.internal.eventhub.history;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.MapUtilsKt;
import com.adobe.marketing.mobile.services.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidEventHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J3\u0010\u0015\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0002\u0010\u0018J+\u0010\u0019\u001a\u00020\r\"\u0004\b\u0000\u0010\u001a2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u0002H\u001a\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u0002H\u001aH\u0002¢\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "()V", "androidEventHistoryDatabase", "Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "deleteEvents", "", "eventHistoryRequests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "handler", "Lcom/adobe/marketing/mobile/EventHistoryResultHandler;", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "getEvents", "enforceOrder", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "notifyHandler", "T", "value", "(Lcom/adobe/marketing/mobile/EventHistoryResultHandler;Ljava/lang/Object;)V", "recordEvent", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidEventHistory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidEventHistory.kt\ncom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,168:1\n13644#2,3:169\n12990#2,3:172\n*S KotlinDebug\n*F\n+ 1 AndroidEventHistory.kt\ncom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory\n*L\n84#1:169,3\n138#1:172,3\n*E\n"})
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
    public void recordEvent(final Event event, final EventHistoryResultHandler<Boolean> handler) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.recordEvent$lambda$0(event, this, handler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordEvent$lambda$0(Event event, AndroidEventHistory androidEventHistory, EventHistoryResultHandler eventHistoryResultHandler) {
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        long jConvertMapToFnv1aHash = MapUtilsKt.convertMapToFnv1aHash(event.getEventData(), event.getMask());
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "%s hash(" + jConvertMapToFnv1aHash + ") for Event(" + event.getUniqueIdentifier() + ')', jConvertMapToFnv1aHash == 0 ? "Not Recording" : "Recording");
        androidEventHistory.notifyHandler(eventHistoryResultHandler, Boolean.valueOf(jConvertMapToFnv1aHash != 0 ? androidEventHistory.androidEventHistoryDatabase.insert(jConvertMapToFnv1aHash, event.getTimestamp()) : false));
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public void getEvents(final EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, final EventHistoryResultHandler<Integer> handler) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(handler, "handler");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.getEvents$lambda$2(eventHistoryRequests, enforceOrder, this, handler);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public void deleteEvents(final EventHistoryRequest[] eventHistoryRequests, final EventHistoryResultHandler<Integer> handler) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.deleteEvents$lambda$4(eventHistoryRequests, this, handler);
            }
        });
    }

    private final <T> void notifyHandler(EventHistoryResultHandler<T> handler, T value) {
        if (handler != null) {
            try {
                handler.call(value);
            } catch (Exception e) {
                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Exception executing event history result handler " + e, new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvents$lambda$2(EventHistoryRequest[] eventHistoryRequestArr, boolean z, AndroidEventHistory androidEventHistory, EventHistoryResultHandler eventHistoryResultHandler) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "$eventHistoryRequests");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        Intrinsics.checkNotNullParameter(eventHistoryResultHandler, "$handler");
        int length = eventHistoryRequestArr.length;
        int i = 0;
        Long newestTimeStamp = null;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        int count = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            EventHistoryRequest eventHistoryRequest = eventHistoryRequestArr[i2];
            i3++;
            long maskAsDecimalHash = eventHistoryRequest.getMaskAsDecimalHash();
            EventHistoryDatabase.QueryResult queryResultQuery = androidEventHistory.androidEventHistoryDatabase.query(maskAsDecimalHash, z ? AndroidEventHistoryKt.adjustedFromDate(eventHistoryRequest, newestTimeStamp) : eventHistoryRequest.getFromDate(), AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "EventHistoryRequest[%d] - (%d of %d) for hash(%d) with enforceOrder(%s) returned %d events", Integer.valueOf(eventHistoryRequestArr.hashCode()), Integer.valueOf(i3), Integer.valueOf(eventHistoryRequestArr.length), Long.valueOf(maskAsDecimalHash), z ? "true" : "false", Integer.valueOf(queryResultQuery != null ? queryResultQuery.getCount() : -1));
            if (queryResultQuery == null) {
                z2 = true;
            } else if (!z || queryResultQuery.getCount() != 0) {
                newestTimeStamp = queryResultQuery.getNewestTimeStamp();
                count += queryResultQuery.getCount();
            }
            i2++;
        }
        if (z2) {
            i = -1;
        } else if (z && count == eventHistoryRequestArr.length) {
            i = 1;
        } else if (!z || count == eventHistoryRequestArr.length) {
            i = count;
        }
        androidEventHistory.notifyHandler(eventHistoryResultHandler, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteEvents$lambda$4(EventHistoryRequest[] eventHistoryRequestArr, AndroidEventHistory androidEventHistory, EventHistoryResultHandler eventHistoryResultHandler) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "$eventHistoryRequests");
        Intrinsics.checkNotNullParameter(androidEventHistory, "this$0");
        int iDelete = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            iDelete += androidEventHistory.androidEventHistoryDatabase.delete(eventHistoryRequest.getMaskAsDecimalHash(), eventHistoryRequest.getFromDate(), AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
        }
        androidEventHistory.notifyHandler(eventHistoryResultHandler, Integer.valueOf(iDelete));
    }
}
