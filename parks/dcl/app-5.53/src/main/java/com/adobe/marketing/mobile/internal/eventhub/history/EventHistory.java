package com.adobe.marketing.mobile.internal.eventhub.history;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¢\u0006\u0002\u0010\nJ3\u0010\u000b\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bH&¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "", "deleteEvents", "", "eventHistoryRequests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "handler", "Lcom/adobe/marketing/mobile/EventHistoryResultHandler;", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "getEvents", "enforceOrder", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "recordEvent", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EventHistory {
    void deleteEvents(EventHistoryRequest[] eventHistoryRequests, EventHistoryResultHandler<Integer> handler);

    void getEvents(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, EventHistoryResultHandler<Integer> handler);

    void recordEvent(Event event, EventHistoryResultHandler<Boolean> handler);
}
