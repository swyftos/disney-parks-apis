package com.braze.support;

import com.braze.models.FeatureFlag;
import com.braze.support.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f15372a = new n();

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize feature flag Json: " + jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final FeatureFlag a(final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        t.f(jSONObject, "featureFlagObject");
        try {
            String string = jSONObject.getString("id");
            t.e(string, "getString(...)");
            boolean z4 = jSONObject.getBoolean("enabled");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            return new FeatureFlag(string, z4, jSONObjectOptJSONObject, JsonUtils.getOptionalString(jSONObject, "fts"));
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.e1
                public final Object invoke() {
                    return n.b(jSONObject);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
