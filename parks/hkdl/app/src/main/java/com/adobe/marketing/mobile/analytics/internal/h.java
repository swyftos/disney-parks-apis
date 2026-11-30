package com.adobe.marketing.mobile.analytics.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class h {
    Object a = null;
    Map<String, Object> b = new HashMap();

    h() {
    }

    boolean a(String str) {
        return this.b.containsKey(str);
    }

    h b(String str) {
        return (h) this.b.get(str);
    }

    void c(String str, h hVar) {
        this.b.put(str, hVar);
    }
}
