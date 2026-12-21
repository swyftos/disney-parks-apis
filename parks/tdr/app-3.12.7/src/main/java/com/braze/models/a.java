package com.braze.models;

import com.braze.support.BrazeLogger;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {
    public static final String b() {
        return "Received null inner banner object. Not parsing.";
    }

    public final Banner a(final JSONObject jSONObject) {
        if (jSONObject == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.g
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.a.a();
                }
            }, 6, (Object) null);
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("banner");
            if (jSONObjectOptJSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.h
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.a.b();
                    }
                }, 6, (Object) null);
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("properties");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            String string = jSONObjectOptJSONObject.getString("id");
            C4448t.e(string, "getString(...)");
            String string2 = jSONObjectOptJSONObject.getString("placement_id");
            C4448t.e(string2, "getString(...)");
            String string3 = jSONObjectOptJSONObject.getString("html");
            C4448t.e(string3, "getString(...)");
            return new Banner(string, string2, string3, jSONObjectOptJSONObject.getBoolean("is_control"), jSONObjectOptJSONObject.getLong("expires_at"), jSONObjectOptJSONObject.getBoolean("is_test_send"), jSONObjectOptJSONObject2);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: M2.i
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.a.b(jSONObject);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize banner Json: " + jSONObject;
    }

    public static final String a() {
        return "Received null banner object. Not parsing.";
    }
}
