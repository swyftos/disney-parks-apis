package com.adobe.marketing.mobile;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeHit {
    private final String datastreamId;
    private final EdgeEndpoint edgeEndpoint;
    private final JSONObject payload;
    private final String requestId = UUID.randomUUID().toString();

    EdgeHit(String str, JSONObject jSONObject, EdgeEndpoint edgeEndpoint) {
        this.datastreamId = str;
        this.payload = jSONObject;
        this.edgeEndpoint = edgeEndpoint;
    }

    String getDatastreamId() {
        return this.datastreamId;
    }

    String getRequestId() {
        return this.requestId;
    }

    EdgeEndpoint getEdgeEndpoint() {
        return this.edgeEndpoint;
    }

    JSONObject getPayload() {
        return this.payload;
    }
}
