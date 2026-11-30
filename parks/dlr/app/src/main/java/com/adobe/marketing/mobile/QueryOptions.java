package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class QueryOptions {
    private Map<String, Object> a;

    QueryOptions() {
    }

    void a(Map<String, Object> map) {
        this.a = map != null ? new HashMap(map) : new HashMap();
    }

    Map<String, Object> b() {
        HashMap map = new HashMap();
        ae.h.b(map, "consent", this.a);
        return map;
    }
}
