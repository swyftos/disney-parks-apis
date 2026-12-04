package com.braze.triggers.config;

import com.braze.support.BrazeLogger;
import com.braze.triggers.config.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15422a;

    public b(JSONObject jSONObject) {
        t.f(jSONObject, "json");
        this.f15422a = jSONObject.optInt("re_eligibility", -1);
    }

    public static final String c() {
        return "Could not convert ReEligibilityConfig to JSON";
    }

    public final Integer d() {
        int i5 = this.f15422a;
        if (i5 > 0) {
            return Integer.valueOf(i5);
        }
        return null;
    }

    public final boolean e() {
        return this.f15422a == -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonKey() throws NoWhenBranchMatchedException {
        try {
            return new JSONObject().put("re_eligibility", this.f15422a);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: f3.a
                public final Object invoke() {
                    return b.c();
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
