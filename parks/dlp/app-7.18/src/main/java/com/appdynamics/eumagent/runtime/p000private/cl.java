package com.appdynamics.eumagent.runtime.p000private;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class cl {
    public final Map<Class, cm> a;

    public cl() {
        HashMap map = new HashMap();
        map.put(String.class, new cm());
        map.put(Long.class, new cm());
        map.put(Boolean.class, new cm());
        map.put(Double.class, new cm());
        map.put(Date.class, new cm());
        this.a = map;
    }

    public final Map<Class, Map<String, Object>> a() {
        Map<Class, Map<String, Object>> mapUnmodifiableMap;
        synchronized (this.a) {
            try {
                HashMap map = new HashMap();
                for (Map.Entry<Class, cm> entry : this.a.entrySet()) {
                    map.put(entry.getKey(), Collections.unmodifiableMap(new HashMap(entry.getValue().a)));
                }
                mapUnmodifiableMap = Collections.unmodifiableMap(map);
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapUnmodifiableMap;
    }
}
