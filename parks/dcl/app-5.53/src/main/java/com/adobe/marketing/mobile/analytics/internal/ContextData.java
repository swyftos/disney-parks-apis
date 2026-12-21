package com.adobe.marketing.mobile.analytics.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
