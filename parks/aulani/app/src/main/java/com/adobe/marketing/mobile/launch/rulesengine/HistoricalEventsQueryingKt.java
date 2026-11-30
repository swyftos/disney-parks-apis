package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: HistoricalEventsQuerying.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\u0010\r\u001a&\u0010\u000e\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u001e\u0010\u0015\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"ASYNC_TIMEOUT", "", "LOG_TAG", "", "SEARCH_TYPE_MOST_RECENT", "SEARCH_TYPE_ORDERED", "convertEventHistoryResultToInt", "", "enforceOrder", "", "eventHistoryResult", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "(Z[Lcom/adobe/marketing/mobile/EventHistoryResult;)I", "getHistoricalEventCount", "requests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "searchType", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "getMostRecentHistoricalEvent", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class HistoricalEventsQueryingKt {
    private static final long ASYNC_TIMEOUT = 1000;
    private static final String LOG_TAG = "historicalEventsQuerying";
    public static final String SEARCH_TYPE_MOST_RECENT = "mostRecent";
    public static final String SEARCH_TYPE_ORDERED = "ordered";

    public static final /* synthetic */ int getHistoricalEventCount(List list, final String str, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(str, "searchType");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        if (Intrinsics.areEqual(str, SEARCH_TYPE_MOST_RECENT)) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Unable to retrieve historical events, unsupported EventHistorySearchType 'mostRecent'", new Object[0]);
            return -1;
        }
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            extensionApi.getHistoricalEvents((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), Intrinsics.areEqual(str, SEARCH_TYPE_ORDERED), new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt.getHistoricalEventCount.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "results");
                    intRef.element = HistoricalEventsQueryingKt.convertEventHistoryResultToInt(Intrinsics.areEqual(str, HistoricalEventsQueryingKt.SEARCH_TYPE_ORDERED), results);
                    countDownLatch.countDown();
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, HistoricalEventsQueryingKt.LOG_TAG, "Unable to retrieve historical events, caused by the error: " + error.getErrorName(), new Object[0]);
                    intRef.element = -1;
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Unable to retrieve historical events, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
            return -1;
        }
    }

    public static final /* synthetic */ int convertEventHistoryResultToInt(boolean z, EventHistoryResult[] eventHistoryResultArr) {
        Intrinsics.checkNotNullParameter(eventHistoryResultArr, "eventHistoryResult");
        if (z) {
            for (EventHistoryResult eventHistoryResult : eventHistoryResultArr) {
                if (eventHistoryResult.count == -1) {
                    return -1;
                }
                if (eventHistoryResult.count == 0) {
                    return 0;
                }
            }
            return 1;
        }
        int i = 0;
        for (EventHistoryResult eventHistoryResult2 : eventHistoryResultArr) {
            if (eventHistoryResult2.count == -1) {
                return -1;
            }
            i += eventHistoryResult2.count;
        }
        return i;
    }

    public static final /* synthetic */ int getMostRecentHistoricalEvent(List list, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = Long.MIN_VALUE;
            extensionApi.getHistoricalEvents((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), false, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt.getMostRecentHistoricalEvent.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "results");
                    int length = results.length;
                    for (int i = 0; i < length; i++) {
                        EventHistoryResult eventHistoryResult = results[i];
                        if (eventHistoryResult.count == -1) {
                            intRef.element = -1;
                            break;
                        }
                        if (eventHistoryResult.newestOccurrence != null && eventHistoryResult.newestOccurrence.longValue() > longRef.element) {
                            longRef.element = eventHistoryResult.newestOccurrence.longValue();
                            intRef.element = i;
                        }
                    }
                    countDownLatch.countDown();
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, HistoricalEventsQueryingKt.LOG_TAG, "Unable to retrieve most recent historical event, caused by the error: " + error.getErrorName(), new Object[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Unable to retrieve most recent historical event, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
            return -1;
        }
    }
}
