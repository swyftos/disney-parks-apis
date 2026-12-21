package com.braze.triggers.config;

import com.braze.support.BrazeLogger;
import com.braze.triggers.config.b;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24900a;

    public b(JSONObject json) {
        C4448t.f(json, "json");
        this.f24900a = json.optInt("re_eligibility", -1);
    }

    public static final String c() {
        return "Could not convert ReEligibilityConfig to JSON";
    }

    public final Integer d() {
        int i10 = this.f24900a;
        if (i10 > 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    public final boolean e() {
        return this.f24900a == -1;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getPropertiesJSONObject() {
        try {
            return new JSONObject().put("re_eligibility", this.f24900a);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: e3.a
                @Override // Ka.a
                public final Object invoke() {
                    return b.c();
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
