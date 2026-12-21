package com.braze.models;

import Ka.l;
import java.util.Objects;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f24259a;

    public f(JSONArray jSONArray) {
        this.f24259a = jSONArray;
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return Boolean.valueOf(Objects.nonNull(this.f24259a.opt(((Number) obj).intValue())));
    }
}
