package com.braze.models.response;

import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f14877a;

    public l(JSONArray jSONArray) {
        this.f14877a = jSONArray;
    }

    public final Object invoke(Object obj) throws JSONException {
        Object obj2 = this.f14877a.get(((Number) obj).intValue());
        if (obj2 != null) {
            return (String) obj2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
