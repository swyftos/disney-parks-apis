package com.braze.models;

import java.util.Objects;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements Function1 {
    public final /* synthetic */ JSONArray a;

    public f(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(Objects.nonNull(this.a.opt(((Number) obj).intValue())));
    }
}
