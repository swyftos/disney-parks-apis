package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HistoricalEventsQuerying.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"ASYNC_TIMEOUT", "", "LOG_TAG", "", "SEARCH_TYPE_ORDERED", HistoricalEventsQueryingKt.LOG_TAG, "", "requests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "searchType", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoricalEventsQuerying.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoricalEventsQuerying.kt\ncom/adobe/marketing/mobile/launch/rulesengine/HistoricalEventsQueryingKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,51:1\n37#2,2:52\n*S KotlinDebug\n*F\n+ 1 HistoricalEventsQuerying.kt\ncom/adobe/marketing/mobile/launch/rulesengine/HistoricalEventsQueryingKt\n*L\n34#1:52,2\n*E\n"})
public final class HistoricalEventsQueryingKt {
    private static final long ASYNC_TIMEOUT = 1000;
    private static final String LOG_TAG = "historicalEventsQuerying";
    private static final String SEARCH_TYPE_ORDERED = "ordered";

    public static final /* synthetic */ int historicalEventsQuerying(List list, String str, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(str, "searchType");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            extensionApi.getHistoricalEvents((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), Intrinsics.areEqual(str, SEARCH_TYPE_ORDERED), new EventHistoryResultHandler() { // from class: com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.EventHistoryResultHandler
                public final void call(Object obj) {
                    HistoricalEventsQueryingKt.historicalEventsQuerying$lambda$0(intRef, countDownLatch, (Integer) obj);
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Unable to retrieve historical events, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void historicalEventsQuerying$lambda$0(Ref.IntRef intRef, CountDownLatch countDownLatch, Integer num) {
        Intrinsics.checkNotNullParameter(intRef, "$eventCounts");
        Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
        Intrinsics.checkNotNullExpressionValue(num, "it");
        intRef.element = num.intValue();
        countDownLatch.countDown();
    }
}
