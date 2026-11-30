package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class SharedStateResult {
    private final SharedStateStatus a;
    private final Map<String, Object> b;

    public SharedStateResult(SharedStateStatus sharedStateStatus, Map<String, Object> map) {
        this.a = sharedStateStatus;
        this.b = map;
    }

    public SharedStateStatus a() {
        return this.a;
    }

    public Map<String, Object> b() {
        return this.b;
    }
}
