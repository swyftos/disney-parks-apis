package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class le extends pj {
    public static final /* synthetic */ int b = 0;

    static {
        pm0.a(Collections.EMPTY_MAP);
    }

    public le(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kw.a(this.a.size()));
        for (Map.Entry entry : this.a.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((yd1) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
