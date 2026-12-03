package com.braze.models;

import Ka.l;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f14782a;

    public g(JSONArray jSONArray) {
        this.f14782a = jSONArray;
    }

    public final Object invoke(Object obj) throws JSONException {
        Object obj2 = this.f14782a.get(((Number) obj).intValue());
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
    }
}
