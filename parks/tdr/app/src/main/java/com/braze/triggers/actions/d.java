package com.braze.triggers.actions;

import Ka.l;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f15392a;

    public d(JSONArray jSONArray) {
        this.f15392a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f15392a.opt(((Number) obj).intValue()) instanceof String);
    }
}
