package com.adobe.marketing.mobile.analytics.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class ContextData {
    Object value = null;
    Map<String, Object> data = new HashMap();

    ContextData() {
    }

    boolean containsKey(String str) {
        return this.data.containsKey(str);
    }

    void put(String str, ContextData contextData) {
        this.data.put(str, contextData);
    }

    ContextData get(String str) {
        return (ContextData) this.data.get(str);
    }

    int size() {
        return this.data.size();
    }
}
