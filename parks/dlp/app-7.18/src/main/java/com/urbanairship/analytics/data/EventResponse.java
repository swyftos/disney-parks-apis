package com.urbanairship.analytics.data;

import com.urbanairship.util.UAMathUtil;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
class EventResponse {
    private final Map headers;

    public EventResponse(Map map) {
        this.headers = map;
    }

    int getMaxTotalSize() {
        String str = (String) this.headers.get("X-UA-Max-Total");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str) * 1024, 10240, 5242880);
        }
        return 10240;
    }

    int getMaxBatchSize() {
        String str = (String) this.headers.get("X-UA-Max-Batch");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str) * 1024, 10240, 512000);
        }
        return 10240;
    }

    int getMinBatchInterval() {
        String str = (String) this.headers.get("X-UA-Min-Batch-Interval");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str), 60000, 604800000);
        }
        return 60000;
    }
}
