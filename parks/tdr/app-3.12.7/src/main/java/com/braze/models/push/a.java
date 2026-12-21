package com.braze.models.push;

import com.braze.enums.d;
import com.braze.models.outgoing.event.b;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(String campaignId, long j10) throws JSONException {
        C4448t.f(campaignId, "campaignId");
        d dVar = d.PUSH_DELIVERY_EVENT;
        JSONObject jSONObjectPut = new JSONObject().put("cid", campaignId);
        C4448t.e(jSONObjectPut, "put(...)");
        super(dVar, jSONObjectPut, j10, 8);
    }

    public final String f() throws JSONException {
        String string = this.f24279b.getString("cid");
        C4448t.e(string, "getString(...)");
        return string;
    }
}
