package com.braze.models.inappmessage;

import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g implements Function1 {
    public final /* synthetic */ JSONArray a;

    public g(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.a.opt(((Number) obj).intValue()) instanceof JSONObject);
    }
}
