package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n3 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.managers.q0 f24713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v2 f24714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f24715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o3 f24716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24717f;

    public n3(Context context, com.braze.managers.q0 pushRegistrationDataProvider, v2 sdkEnablementProvider, t0 delayedInitializationProvider, String str, String str2) {
        C4448t.f(context, "context");
        C4448t.f(pushRegistrationDataProvider, "pushRegistrationDataProvider");
        C4448t.f(sdkEnablementProvider, "sdkEnablementProvider");
        C4448t.f(delayedInitializationProvider, "delayedInitializationProvider");
        this.f24713b = pushRegistrationDataProvider;
        this.f24714c = sdkEnablementProvider;
        this.f24715d = delayedInitializationProvider;
        this.f24716e = new o3(context, str, str2);
        this.f24717f = str;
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

    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.l outboundObject, boolean z10) {
        n3 n3Var;
        C4448t.f(outboundObject, "outboundObject");
        JSONObject jSONObject = outboundObject.f24310a;
        if (z10) {
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_TOKEN;
            if (jSONObject.has(dataStoreKey.getKey())) {
                o3 o3Var = this.f24716e;
                String strOptString = jSONObject.optString("push_token");
                C4448t.e(strOptString, "optString(...)");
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
                    o3 o3Var2 = n3Var.f24716e;
                    DataStoreKey dataStoreKey2 = DataStoreKey.SERIALIZED_USER_OBJECT;
                    String string = jSONObjectPlus.toString();
                    C4448t.e(string, "toString(...)");
                    o3Var2.writeData(dataStoreKey2, string);
                }
                jSONObjectPlus.put("custom", jSONObjectOptJSONObject);
            }
            n3Var = this;
        } catch (JSONException e10) {
            n3Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) n3Var, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.b2
                @Override // Ka.a
                public final Object invoke() {
                    return n3.i();
                }
            }, 4, (Object) null);
        }
        o3 o3Var3 = n3Var.f24716e;
        DataStoreKey dataStoreKey3 = DataStoreKey.SERIALIZED_USER_OBJECT;
        String string2 = jSONObjectPlus.toString();
        C4448t.e(string2, "toString(...)");
        o3Var3.writeData(dataStoreKey3, string2);
    }

    public final JSONObject g() {
        JSONObject jSONObjectH = h();
        if (jSONObjectH.has("custom")) {
            try {
                JSONObject jSONObject = jSONObjectH.getJSONObject("custom");
                C4448t.e(jSONObject, "getJSONObject(...)");
                return jSONObject;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.Z1
                    @Override // Ka.a
                    public final Object invoke() {
                        return n3.d();
                    }
                }, 4, (Object) null);
            }
        }
        return new JSONObject();
    }

    public final JSONObject h() {
        final String string = this.f24716e.readString(DataStoreKey.SERIALIZED_USER_OBJECT, null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.d2
                @Override // Ka.a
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.Y1
                    @Override // Ka.a
                    public final Object invoke() {
                        return n3.k();
                    }
                }, 6, (Object) null);
                this.f24716e.clearData(DataStoreKey.PUSH_TOKEN);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.l c() throws InterruptedException {
        StringUtils.ifNonEmpty(this.f24717f, new Ka.l() { // from class: a3.e2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n3.a(this.f14537a, (String) obj);
            }
        });
        JSONObject jSONObjectH = h();
        a(jSONObjectH);
        this.f24716e.clearData(DataStoreKey.SERIALIZED_USER_OBJECT);
        return new com.braze.models.outgoing.l(jSONObjectH);
    }

    public static final String d(String str, Object obj) {
        return "Failed to write to user object json from DataStore with key: [" + str + "] value: [" + obj + "]";
    }

    public final boolean c(JSONObject jSONObject) {
        if (!this.f24714c.a() && !this.f24715d.c()) {
            o3 o3Var = this.f24716e;
            DataStoreKey dataStoreKey = DataStoreKey.SERIALIZED_USER_OBJECT;
            String string = jSONObject.toString();
            C4448t.e(string, "toString(...)");
            o3Var.writeData(dataStoreKey, string);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.c2
            @Override // Ka.a
            public final Object invoke() {
                return n3.a(this.f14531a);
            }
        }, 6, (Object) null);
        return false;
    }

    public final boolean c(final String key, final Object obj) {
        Object obj2;
        C4448t.f(key, "key");
        JSONObject jSONObjectH = h();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.a2
                    @Override // Ka.a
                    public final Object invoke() {
                        return n3.d(key, obj);
                    }
                }, 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectH.put(key, obj2);
        return c(jSONObjectH);
    }

    public static final String a(String str) {
        return "Failed to load user object json from DataStore with json string: " + str;
    }

    public final void a(JSONObject outboundJson) {
        C4448t.f(outboundJson, "outboundJson");
        try {
            String strB = ((com.braze.managers.z0) this.f24713b).b();
            if (strB == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.V1
                    @Override // Ka.a
                    public final Object invoke() {
                        return n3.e();
                    }
                }, 7, (Object) null);
            } else {
                if (C4448t.a(strB, this.f24716e.readString(DataStoreKey.PUSH_TOKEN, null))) {
                    return;
                }
                outboundJson.put("push_token", strB);
            }
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.W1
                @Override // Ka.a
                public final Object invoke() {
                    return n3.f();
                }
            }, 4, (Object) null);
        }
    }

    public static final G a(n3 n3Var, String it) {
        C4448t.f(it, "it");
        n3Var.c("user_id", it);
        return G.f62060a;
    }

    public static final String a(n3 n3Var) {
        return "SDK delayed initialization mode: " + n3Var.f24715d.c() + " and GDPR disabled mode: " + n3Var.f24714c.a() + ". Not writing to user cache.";
    }

    public final boolean a(final String key, final Object obj) {
        Object obj2;
        C4448t.f(key, "key");
        JSONObject jSONObjectG = g();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.X1
                    @Override // Ka.a
                    public final Object invoke() {
                        return n3.b(key, obj);
                    }
                }, 4, (Object) null);
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectG.put(key, obj2);
        return c("custom", jSONObjectG);
    }
}
