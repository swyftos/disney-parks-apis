package com.braze.models.inappmessage;

import Ka.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f14793a;

    public g(JSONArray jSONArray) {
        this.f14793a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f14793a.opt(((Number) obj).intValue()) instanceof JSONObject);
    }
}
