package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidEventHistory.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0007\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"adjustedToDate", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "getAdjustedToDate", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;)J", "adjustedFromDate", "latestEventOccurrence", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;Ljava/lang/Long;)J", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AndroidEventHistoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long getAdjustedToDate(EventHistoryRequest eventHistoryRequest) {
        return eventHistoryRequest.getToDate() == 0 ? System.currentTimeMillis() : eventHistoryRequest.getToDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long adjustedFromDate(EventHistoryRequest eventHistoryRequest, Long l) {
        if (l == null) {
            return eventHistoryRequest.getFromDate();
        }
        return Math.max(l.longValue(), eventHistoryRequest.getFromDate());
    }
}
