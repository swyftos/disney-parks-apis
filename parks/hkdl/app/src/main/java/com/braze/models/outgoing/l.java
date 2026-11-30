package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l implements IPutIntoJson, m {
    public final JSONObject a;
    public final JSONArray b;

    public l(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "userObject");
        this.a = jSONObject;
        this.b = new JSONArray().put(jSONObject);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        JSONArray jSONArray = this.b;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArrayForJsonPut");
        return jSONArray;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.a.length() == 0 || (this.a.length() == 1 && this.a.has("user_id"));
    }
}
