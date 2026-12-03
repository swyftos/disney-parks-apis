package com.braze.models;

import Ka.l;
import java.util.Objects;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f14781a;

    public f(JSONArray jSONArray) {
        this.f14781a = jSONArray;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(Objects.nonNull(this.f14781a.opt(((Number) obj).intValue())));
    }
}
