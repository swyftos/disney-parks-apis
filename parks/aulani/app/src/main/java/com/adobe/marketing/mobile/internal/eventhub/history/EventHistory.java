package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventHistory.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¢\u0006\u0002\u0010\nJ9\u0010\u000b\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\bH&¢\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bH&¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "", "deleteEvents", "", "eventHistoryRequests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "callback", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "getEvents", "enforceOrder", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "recordEvent", "event", "Lcom/adobe/marketing/mobile/Event;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface EventHistory {
    void deleteEvents(EventHistoryRequest[] eventHistoryRequests, AdobeCallbackWithError<Integer> callback);

    void getEvents(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, AdobeCallbackWithError<EventHistoryResult[]> callback);

    void recordEvent(Event event, AdobeCallbackWithError<Boolean> callback);
}
