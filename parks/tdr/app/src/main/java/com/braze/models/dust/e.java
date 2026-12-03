package com.braze.models.dust;

import com.braze.models.dust.e;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f14774a = new e();

    public static final String b(JSONObject jSONObject) {
        return "Failed to parse json. Returning unknown.\n" + jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    public final g a(final JSONObject jSONObject) throws JSONException, NoWhenBranchMatchedException {
        String strOptString;
        Long lValueOf;
        String strOptString2;
        t.f(jSONObject, "json");
        String string = jSONObject.getString("type");
        f fVar = f.UNKNOWN;
        if (t.a(string, "ccr")) {
            return new a();
        }
        String str = null;
        if (!t.a(string, "ttl")) {
            if (!t.a(string, "ddr")) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: P2.a
                    public final Object invoke() {
                        return e.b(jSONObject);
                    }
                }, 7, (Object) null);
                return new d();
            }
            t.f(jSONObject, "json");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("body");
            long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("r_ms", 500L) : 500L;
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("e")) != null && strOptString.length() > 0) {
                str = strOptString;
            }
            return new b(jOptLong, str);
        }
        t.f(jSONObject, "json");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("body");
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
