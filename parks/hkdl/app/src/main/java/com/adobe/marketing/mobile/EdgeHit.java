package com.adobe.marketing.mobile;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeHit {
    private final String a;
    private final String b = UUID.randomUUID().toString();
    private final JSONObject c;
    private final EdgeEndpoint d;

    EdgeHit(String str, JSONObject jSONObject, EdgeEndpoint edgeEndpoint) {
        this.a = str;
        this.c = jSONObject;
        this.d = edgeEndpoint;
    }

    String a() {
        return this.a;
    }

    EdgeEndpoint b() {
        return this.d;
    }

    JSONObject c() {
        return this.c;
    }

    String d() {
        return this.b;
    }
}
