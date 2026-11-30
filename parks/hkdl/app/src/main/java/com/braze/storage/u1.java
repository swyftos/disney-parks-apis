package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.NoSuchAlgorithmException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class u1 extends b {
    public final com.braze.managers.l0 b;
    public final j1 c;
    public final q0 d;
    public final SharedPreferences e;
    public final SharedPreferences f;
    public String g;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public u1(Context context, com.braze.managers.l0 l0Var, j1 j1Var, q0 q0Var, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l0Var, "pushRegistrationDataProvider");
        Intrinsics.checkNotNullParameter(j1Var, "sdkEnablementProvider");
        Intrinsics.checkNotNullParameter(q0Var, "delayedInitializationProvider");
        this.b = l0Var;
        this.c = j1Var;
        this.d = q0Var;
        this.g = str;
        String cacheFileSuffix = StringUtils.getCacheFileSuffix(context, str, str2);
        this.e = context.getSharedPreferences("com.appboy.storage.user_cache.v3" + cacheFileSuffix, 0);
        this.f = context.getSharedPreferences("com.braze.storage.user_cache.push_token_store" + cacheFileSuffix, 0);
    }

    public static final String b(String str, Object obj) {
        return "Could not write to custom attributes json object with key: [" + str + "] value: [" + obj + "]";
    }

    public static final String d() {
        return "Could not create custom attributes json object from preferences";
    }

    public static final String e() {
        return "No push token available to add to attributes object.";
    }

    public static final String f() {
        return "Couldn't add push token to outbound json";
    }

    public static final String i() {
        return "Failed to add merged custom attributes back to user object.";
    }

    public static final String k() {
        return "Push token cache cleared via sendPushTokenOnNextExport.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.l lVar, boolean z) throws NoWhenBranchMatchedException {
        u1 u1Var;
        Intrinsics.checkNotNullParameter(lVar, "outboundObject");
        JSONObject jSONObject = lVar.a;
        if (z) {
            if (jSONObject.has("push_token")) {
                this.f.edit().putString("push_token", jSONObject.optString("push_token")).apply();
                return;
            }
            return;
        }
        JSONObject jSONObjectH = h();
        JSONObject jSONObjectPlus = JsonUtils.plus(jSONObject, jSONObjectH);
        jSONObjectPlus.remove("push_token");
        JSONObject jSONObjectOptJSONObject = jSONObjectH.optJSONObject("custom");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("custom");
        try {
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                jSONObjectPlus.put("custom", JsonUtils.plus(jSONObjectOptJSONObject2, jSONObjectOptJSONObject));
            } else {
                if (jSONObjectOptJSONObject == null) {
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectPlus.put("custom", jSONObjectOptJSONObject2);
                    }
                    u1Var = this;
                    u1Var.e.edit().putString("user_cache_attributes_object", JSONObjectInstrumentation.toString(jSONObjectPlus)).apply();
                }
                jSONObjectPlus.put("custom", jSONObjectOptJSONObject);
            }
            u1Var = this;
        } catch (JSONException e) {
            u1Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) u1Var, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.i5
                public final Object invoke() {
                    return com.braze.storage.u1.i();
                }
            }, 4, (Object) null);
        }
        u1Var.e.edit().putString("user_cache_attributes_object", JSONObjectInstrumentation.toString(jSONObjectPlus)).apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject g() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectH = h();
        if (jSONObjectH.has("custom")) {
            try {
                JSONObject jSONObject = jSONObjectH.getJSONObject("custom");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                return jSONObject;
            } catch (JSONException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.f5
                    public final Object invoke() {
                        return com.braze.storage.u1.d();
                    }
                }, 4, (Object) null);
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject h() throws NoWhenBranchMatchedException {
        final String string = this.e.getString("user_cache_attributes_object", null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.h5
                public final Object invoke() {
                    return com.braze.storage.u1.a(string);
                }
            }, 4, (Object) null);
            return new JSONObject();
        }
    }

    public final synchronized void j() {
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.c5
                    public final Object invoke() {
                        return com.braze.storage.u1.k();
                    }
                }, 6, (Object) null);
                this.f.edit().clear().apply();
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.l c() throws NoWhenBranchMatchedException {
        StringUtils.ifNonEmpty(this.g, new Function1() { // from class: vf.j5
            public final Object invoke(Object obj) {
                return com.braze.storage.u1.a(this.a, (String) obj);
            }
        });
        JSONObject jSONObjectH = h();
        a(jSONObjectH);
        this.e.edit().clear().apply();
        return new com.braze.models.outgoing.l(jSONObjectH);
    }

    public static final String d(String str, Object obj) {
        return "Failed to write to user object json from prefs with key: [" + str + "] value: [" + obj + "]";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean c(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        if (!this.c.a() && !this.d.a.getBoolean("delayed_initialization_enabled", false)) {
            this.e.edit().putString("user_cache_attributes_object", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: vf.g5
            public final Object invoke() {
                return com.braze.storage.u1.a(this.a);
            }
        }, 6, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean c(final String str, final Object obj) throws NoWhenBranchMatchedException {
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "key");
        JSONObject jSONObjectH = h();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.e5
                    public final Object invoke() {
                        return com.braze.storage.u1.d(str, obj);
                    }
                }, 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectH.put(str, obj2);
        return c(jSONObjectH);
    }

    public static final String a(String str) {
        return "Failed to load user object json from prefs with json string: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONObject, "outboundJson");
        try {
            String strB = ((com.braze.managers.u0) this.b).b();
            if (strB == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.k5
                    public final Object invoke() {
                        return com.braze.storage.u1.e();
                    }
                }, 7, (Object) null);
            } else {
                if (Intrinsics.areEqual(strB, this.f.getString("push_token", null))) {
                    return;
                }
                jSONObject.put("push_token", strB);
            }
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.l5
                public final Object invoke() {
                    return com.braze.storage.u1.f();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(u1 u1Var, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "it");
        u1Var.c("user_id", str);
        return Unit.INSTANCE;
    }

    public static final String a(u1 u1Var) {
        return "SDK delayed initialization mode: " + u1Var.d.c() + " and GDPR disabled mode: " + u1Var.c.a() + ". Not writing to user cache.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str, final Object obj) throws NoWhenBranchMatchedException {
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "key");
        JSONObject jSONObjectG = g();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.d5
                    public final Object invoke() {
                        return com.braze.storage.u1.b(str, obj);
                    }
                }, 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectG.put(str, obj2);
        return c("custom", jSONObjectG);
    }
}
