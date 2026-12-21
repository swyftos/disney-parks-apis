package com.braze.models.inappmessage;

import Ka.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f24271a;

    public g(JSONArray jSONArray) {
        this.f24271a = jSONArray;
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f24271a.opt(((Number) obj).intValue()) instanceof JSONObject);
    }
}
