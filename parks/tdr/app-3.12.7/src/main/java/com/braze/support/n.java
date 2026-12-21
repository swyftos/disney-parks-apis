package com.braze.support;

import com.braze.models.FeatureFlag;
import com.braze.support.n;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f24850a = new n();

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize feature flag Json: " + jSONObject;
    }

    public final FeatureFlag a(final JSONObject featureFlagObject) {
        C4448t.f(featureFlagObject, "featureFlagObject");
        try {
            String string = featureFlagObject.getString("id");
            C4448t.e(string, "getString(...)");
            boolean z10 = featureFlagObject.getBoolean("enabled");
            JSONObject jSONObjectOptJSONObject = featureFlagObject.optJSONObject("properties");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            return new FeatureFlag(string, z10, jSONObjectOptJSONObject, JsonUtils.getOptionalString(featureFlagObject, "fts"));
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: b3.e1
                @Override // Ka.a
                public final Object invoke() {
                    return n.b(featureFlagObject);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
