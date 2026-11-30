package com.braze.triggers.actions;

import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements Function1 {
    public final /* synthetic */ JSONArray a;

    public d(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.a.opt(((Number) obj).intValue()) instanceof String);
    }
}
