package com.launchdarkly.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class b {
    private final b a;
    private final Map<String, LDValue> b;

    b() {
        this(null);
    }

    private void b(Map<String, LDValue> map) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.b(map);
        }
        for (Map.Entry<String, LDValue> entry : this.b.entrySet()) {
            String key = entry.getKey();
            LDValue value = entry.getValue();
            if (value.k()) {
                map.remove(key);
            } else {
                map.put(key, value);
            }
        }
    }

    Map<String, LDValue> a() {
        if (this.a == null) {
            return this.b;
        }
        HashMap map = new HashMap();
        b(map);
        return map;
    }

    LDValue c(String str) {
        while (this != null) {
            LDValue lDValue = this.b.get(str);
            if (lDValue != null) {
                if (lDValue.k()) {
                    return null;
                }
                return lDValue;
            }
            this = this.a;
        }
        return null;
    }

    void d(String str, LDValue lDValue) {
        this.b.put(str, lDValue);
    }

    void e(String str) {
        if (this.a == null) {
            this.b.remove(str);
        } else {
            this.b.put(str, LDValue.v());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return a().equals(((b) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    b(b bVar) {
        this.a = bVar;
        this.b = new HashMap();
    }
}
