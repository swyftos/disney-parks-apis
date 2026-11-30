package sc;

import com.adobe.marketing.mobile.EventHistoryRequest;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/EventHistoryRequest;", "", "latestEventOccurrence", "c", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;Ljava/lang/Long;)J", "d", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;)J", "adjustedToDate", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(EventHistoryRequest eventHistoryRequest, Long l) {
        return l == null ? eventHistoryRequest.a() : Math.max(l.longValue(), eventHistoryRequest.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(EventHistoryRequest eventHistoryRequest) {
        return eventHistoryRequest.c() == 0 ? System.currentTimeMillis() : eventHistoryRequest.c();
    }
}
