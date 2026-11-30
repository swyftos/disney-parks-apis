package com.braze.support;

import com.braze.models.FeatureFlag;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m {
    public static final m a = new m();

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize feature flag Json: " + jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final FeatureFlag a(final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONObject, "featureFlagObject");
        try {
            String string = jSONObject.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            boolean z = jSONObject.getBoolean("enabled");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            return new FeatureFlag(string, z, jSONObjectOptJSONObject, JsonUtils.getOptionalString(jSONObject, "fts"));
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.c3
                public final Object invoke() {
                    return com.braze.support.m.b(jSONObject);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
