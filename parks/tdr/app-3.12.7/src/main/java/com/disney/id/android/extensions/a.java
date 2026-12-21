package com.disney.id.android.extensions;

import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: JSONExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lorg/json/JSONObject;", "", "name", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;", "", "b", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "OneID_release"}, k = 2, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a {
    public static final Boolean a(JSONObject jSONObject, String name) {
        C4448t.f(jSONObject, "<this>");
        C4448t.f(name, "name");
        try {
            return Boolean.valueOf(jSONObject.getBoolean(name));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final Integer b(JSONObject jSONObject, String name) {
        C4448t.f(jSONObject, "<this>");
        C4448t.f(name, "name");
        try {
            return Integer.valueOf(jSONObject.getInt(name));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final String c(JSONObject jSONObject, String name) {
        C4448t.f(jSONObject, "<this>");
        C4448t.f(name, "name");
        try {
            return jSONObject.getString(name);
        } catch (JSONException unused) {
            return null;
        }
    }
}
