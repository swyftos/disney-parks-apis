package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.util.MapUtilsKt;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class EventHistoryRequest {
    private final long fromDate;
    private final Map<String, Object> map;
    private final long toDate;

    public EventHistoryRequest(Map<String, Object> map, long j, long j2) {
        this.map = map;
        this.fromDate = j;
        this.toDate = j2;
    }

    public long getMaskAsDecimalHash() {
        return MapUtilsKt.convertMapToFnv1aHash(this.map, null);
    }

    public long getFromDate() {
        return this.fromDate;
    }

    public long getToDate() {
        return this.toDate;
    }
}
