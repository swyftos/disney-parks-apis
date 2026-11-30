package com.braze.models.push;

import com.braze.enums.c;
import com.braze.models.outgoing.event.b;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "campaignId");
        c cVar = c.PUSH_DELIVERY_EVENT;
        JSONObject jSONObjectPut = new JSONObject().put("cid", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        super(cVar, jSONObjectPut, j, 8);
    }

    public final String e() throws JSONException {
        String string = this.b.getString("cid");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
