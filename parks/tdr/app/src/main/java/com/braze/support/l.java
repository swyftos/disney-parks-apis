package com.braze.support;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f15370a;

    public l(JSONArray jSONArray) {
        this.f15370a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f15370a.opt(((Number) obj).intValue()) instanceof JSONObject);
    }
}
