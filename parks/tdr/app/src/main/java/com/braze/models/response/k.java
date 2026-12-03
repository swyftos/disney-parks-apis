package com.braze.models.response;

import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f14876a;

    public k(JSONArray jSONArray) {
        this.f14876a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f14876a.opt(((Number) obj).intValue()) instanceof String);
    }
}
