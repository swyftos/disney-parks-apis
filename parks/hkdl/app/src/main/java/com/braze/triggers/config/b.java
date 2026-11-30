package com.braze.triggers.config;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements a {
    public final int a;

    public b(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        this.a = jSONObject.optInt("re_eligibility", -1);
    }

    public static final String b() {
        return "Could not convert ReEligibilityConfig to JSON";
    }

    public final Integer c() {
        int i = this.a;
        if (i > 0) {
            return Integer.valueOf(i);
        }
        return null;
    }

    public final boolean d() {
        return this.a == -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getValue() throws NoWhenBranchMatchedException {
        try {
            return new JSONObject().put("re_eligibility", this.a);
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: zf.a
                public final Object invoke() {
                    return com.braze.triggers.config.b.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
