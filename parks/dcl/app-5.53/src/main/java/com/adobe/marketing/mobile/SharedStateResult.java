package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SharedStateResult {
    private final SharedStateStatus status;
    private final Map<String, Object> value;

    public SharedStateResult(SharedStateStatus sharedStateStatus, Map<String, Object> map) {
        this.status = sharedStateStatus;
        this.value = map;
    }

    public SharedStateStatus getStatus() {
        return this.status;
    }

    public Map<String, Object> getValue() {
        return this.value;
    }
}
