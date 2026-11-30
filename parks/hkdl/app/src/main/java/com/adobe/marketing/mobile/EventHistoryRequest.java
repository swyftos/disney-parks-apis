package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.util.k;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class EventHistoryRequest {
    private final Map<String, Object> a;
    private final long b;
    private final long c;

    public EventHistoryRequest(Map<String, Object> map, long j, long j2) {
        this.a = map;
        this.b = j;
        this.c = j2;
    }

    public long a() {
        return this.b;
    }

    public long b() {
        return k.a(this.a, null);
    }

    public long c() {
        return this.c;
    }
}
