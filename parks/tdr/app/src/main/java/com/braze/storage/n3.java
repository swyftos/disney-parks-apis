package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n3 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.managers.q0 f15235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v2 f15236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f15237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o3 f15238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f15239f;

    public n3(Context context, com.braze.managers.q0 q0Var, v2 v2Var, t0 t0Var, String str, String str2) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(q0Var, "pushRegistrationDataProvider");
        kotlin.jvm.internal.t.f(v2Var, "sdkEnablementProvider");
        kotlin.jvm.internal.t.f(t0Var, "delayedInitializationProvider");
        this.f15235b = q0Var;
        this.f15236c = v2Var;
        this.f15237d = t0Var;
        this.f15238e = new o3(context, str, str2);
        this.f15239f = str;
    }

    public static final String b(String str, Object obj) {
        return "Could not write to custom attributes json object with key: [" + str + "] value: [" + obj + "]";
    }

    public static final String d() {
        return "Could not create custom attributes json object from DataStore.";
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
    public final void c(com.braze.models.outgoing.l lVar, boolean z4) throws NoWhenBranchMatchedException {
        n3 n3Var;
        kotlin.jvm.internal.t.f(lVar, "outboundObject");
        JSONObject jSONObject = lVar.f14832a;
        if (z4) {
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_TOKEN;
            if (jSONObject.has(dataStoreKey.getKey())) {
                o3 o3Var = this.f15238e;
                String strOptString = jSONObject.optString("push_token");
                kotlin.jvm.internal.t.e(strOptString, "optString(...)");
                o3Var.writeData(dataStoreKey, strOptString);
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
                    n3Var = this;
                    o3 o3Var2 = n3Var.f15238e;
                    DataStoreKey dataStoreKey2 = DataStoreKey.SERIALIZED_USER_OBJECT;
                    String string = jSONObjectPlus.toString();
                    kotlin.jvm.internal.t.e(string, "toString(...)");
                    o3Var2.writeData(dataStoreKey2, string);
                }
                jSONObjectPlus.put("custom", jSONObjectOptJSONObject);
            }
            n3Var = this;
        } catch (JSONException e5) {
            n3Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n3Var, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.b2
                public final Object invoke() {
                    return n3.i();
                }
            }, 4, (Object) null);
        }
        o3 o3Var3 = n3Var.f15238e;
        DataStoreKey dataStoreKey3 = DataStoreKey.SERIALIZED_USER_OBJECT;
        String string2 = jSONObjectPlus.toString();
        kotlin.jvm.internal.t.e(string2, "toString(...)");
        o3Var3.writeData(dataStoreKey3, string2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject g() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectH = h();
        if (jSONObjectH.has("custom")) {
            try {
                JSONObject jSONObject = jSONObjectH.getJSONObject("custom");
                kotlin.jvm.internal.t.e(jSONObject, "getJSONObject(...)");
                return jSONObject;
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.Z1
                    public final Object invoke() {
                        return n3.d();
                    }
                }, 4, (Object) null);
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject h() throws NoWhenBranchMatchedException {
        final String string = this.f15238e.readString(DataStoreKey.SERIALIZED_USER_OBJECT, null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.d2
                public final Object invoke() {
                    return n3.a(string);
                }
            }, 4, (Object) null);
            return new JSONObject();
        }
    }

    public final synchronized void j() {
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.Y1
                    public final Object invoke() {
                        return n3.k();
                    }
                }, 6, (Object) null);
                this.f15238e.clearData(DataStoreKey.PUSH_TOKEN);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.l c() throws NoWhenBranchMatchedException {
        StringUtils.ifNonEmpty(this.f15239f, new Ka.l() { // from class: b3.e2
            public final Object invoke(Object obj) {
                return n3.a(this.f13316a, (String) obj);
            }
        });
        JSONObject jSONObjectH = h();
        a(jSONObjectH);
        this.f15238e.clearData(DataStoreKey.SERIALIZED_USER_OBJECT);
        return new com.braze.models.outgoing.l(jSONObjectH);
    }

    public static final String d(String str, Object obj) {
        return "Failed to write to user object json from DataStore with key: [" + str + "] value: [" + obj + "]";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean c(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        if (!this.f15236c.a() && !this.f15237d.c()) {
            o3 o3Var = this.f15238e;
            DataStoreKey dataStoreKey = DataStoreKey.SERIALIZED_USER_OBJECT;
            String string = jSONObject.toString();
            kotlin.jvm.internal.t.e(string, "toString(...)");
            o3Var.writeData(dataStoreKey, string);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.c2
            public final Object invoke() {
                return n3.a(this.f13310a);
            }
        }, 6, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean c(final String str, final Object obj) throws NoWhenBranchMatchedException {
        Object obj2;
        kotlin.jvm.internal.t.f(str, "key");
        JSONObject jSONObjectH = h();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.a2
                    public final Object invoke() {
                        return n3.d(str, obj);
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
        return "Failed to load user object json from DataStore with json string: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(jSONObject, "outboundJson");
        try {
            String strB = ((com.braze.managers.z0) this.f15235b).b();
            if (strB == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.V1
                    public final Object invoke() {
                        return n3.e();
                    }
                }, 7, (Object) null);
            } else {
                if (kotlin.jvm.internal.t.a(strB, this.f15238e.readString(DataStoreKey.PUSH_TOKEN, null))) {
                    return;
                }
                jSONObject.put("push_token", strB);
            }
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.W1
                public final Object invoke() {
                    return n3.f();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(n3 n3Var, String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "it");
        n3Var.c("user_id", str);
        return G.a;
    }

    public static final String a(n3 n3Var) {
        return "SDK delayed initialization mode: " + n3Var.f15237d.c() + " and GDPR disabled mode: " + n3Var.f15236c.a() + ". Not writing to user cache.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str, final Object obj) throws NoWhenBranchMatchedException {
        Object obj2;
        kotlin.jvm.internal.t.f(str, "key");
        JSONObject jSONObjectG = g();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.X1
                    public final Object invoke() {
                        return n3.b(str, obj);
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
