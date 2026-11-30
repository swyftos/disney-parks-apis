package com.braze.triggers.actions;

import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements Function1 {
    public final /* synthetic */ JSONArray a;

    public e(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    public final Object invoke(Object obj) throws JSONException {
        Object obj2 = this.a.get(((Number) obj).intValue());
        if (obj2 != null) {
            return (String) obj2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
