package com.braze.models.dust;

import com.braze.models.dust.e;
import com.braze.support.BrazeLogger;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f24252a = new e();

    public static final String b(JSONObject jSONObject) {
        return "Failed to parse json. Returning unknown.\n" + jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    public final g a(final JSONObject json) throws JSONException {
        String strOptString;
        Long lValueOf;
        String strOptString2;
        C4448t.f(json, "json");
        String string = json.getString("type");
        f fVar = f.UNKNOWN;
        if (C4448t.a(string, "ccr")) {
            return new a();
        }
        String str = null;
        if (!C4448t.a(string, "ttl")) {
            if (!C4448t.a(string, "ddr")) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: O2.a
                    @Override // Ka.a
                    public final Object invoke() {
                        return e.b(json);
                    }
                }, 7, (Object) null);
                return new d();
            }
            C4448t.f(json, "json");
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("body");
            long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("r_ms", 500L) : 500L;
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("e")) != null && strOptString.length() > 0) {
                str = strOptString;
            }
            return new b(jOptLong, str);
        }
        C4448t.f(json, "json");
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("body");
        if (jSONObjectOptJSONObject2 != null) {
            long jOptLong2 = jSONObjectOptJSONObject2.optLong("t_ms", -1L);
            lValueOf = Long.valueOf(jOptLong2);
            if (jOptLong2 <= 0) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (jSONObjectOptJSONObject2 != null && (strOptString2 = jSONObjectOptJSONObject2.optString("rcs")) != null && strOptString2.length() > 0) {
            str = strOptString2;
        }
        return new c(lValueOf, str);
    }
}
