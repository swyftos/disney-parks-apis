package com.braze.models.push;

import com.braze.enums.d;
import com.braze.models.outgoing.event.b;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, long j5) throws JSONException {
        t.f(str, "campaignId");
        d dVar = d.PUSH_DELIVERY_EVENT;
        JSONObject jSONObjectPut = new JSONObject().put("cid", str);
        t.e(jSONObjectPut, "put(...)");
        super(dVar, jSONObjectPut, j5, 8);
    }

    public final String f() throws JSONException {
        String string = this.f14801b.getString("cid");
        t.e(string, "getString(...)");
        return string;
    }
}
