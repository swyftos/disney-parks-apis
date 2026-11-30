package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class QueryOptions {
    private Map<String, Object> a;

    QueryOptions() {
    }

    void a(Map<String, Object> map) {
        this.a = map != null ? new HashMap(map) : new HashMap();
    }

    Map<String, Object> b() {
        HashMap map = new HashMap();
        td.h.b(map, "consent", this.a);
        return map;
    }
}
