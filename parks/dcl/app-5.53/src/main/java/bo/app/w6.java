package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.enums.Gender;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.models.outgoing.AttributionData;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import com.braze.support.ValidationUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public final class w6 extends bo.app.a {
    public static final a g = new a(null);
    private final l2 b;
    private final g5 c;
    private final SharedPreferences d;
    private final SharedPreferences e;
    private String f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "No push token available to add to attributes object.";
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Couldn't add push token to outbound json";
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not create custom attributes json object from preferences";
        }
    }

    static final class e extends Lambda implements Function0 {
        public static final e b = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to add merged custom attributes back to user object.";
        }
    }

    static final class f extends Lambda implements Function0 {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Push token cache cleared.";
        }
    }

    static final class g extends Lambda implements Function1 {
        g() {
            super(1);
        }

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            w6.this.c("user_id", str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to load user object json from prefs with json string: " + this.b;
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ JSONObject c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, JSONObject jSONObject) {
            super(0);
            this.b = str;
            this.c = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to write to user object json from prefs with key: [" + this.b + "] value: [" + this.c + "] ";
        }
    }

    static final class j extends Lambda implements Function0 {
        public static final j b = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "SDK is disabled. Not writing to user cache.";
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, Object obj) {
            super(0);
            this.b = str;
            this.c = obj;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not write to custom attributes json object with key: [" + this.b + "] value: [" + this.c + ']';
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Object obj) {
            super(0);
            this.b = str;
            this.c = obj;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to write to user object json from prefs with key: [" + this.b + "] value: [" + this.c + ']';
        }
    }

    public /* synthetic */ w6(Context context, l2 l2Var, g5 g5Var, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, l2Var, g5Var, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2);
    }

    private final JSONObject e() {
        JSONObject jSONObjectF = f();
        if (jSONObjectF.has("custom")) {
            try {
                JSONObject jSONObject = jSONObjectF.getJSONObject("custom");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "userObjectFromCache.getJ…OM_ATTRIBUTES_OBJECT_KEY)");
                return jSONObject;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, d.b);
            }
        }
        return new JSONObject();
    }

    public final synchronized boolean c(String str) {
        return c("email", str);
    }

    public final JSONObject f() {
        String string = this.d.getString("user_cache_attributes_object", null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new h(string));
            return new JSONObject();
        }
    }

    public final synchronized void g(String str) {
        c("last_name", str);
    }

    public final synchronized boolean h(String str) {
        return c("phone", str);
    }

    public final synchronized void i(String str) {
        this.f = str;
        c("user_id", str);
    }

    public final synchronized boolean j(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return b(ValidationUtils.ensureBrazeFieldLength(str), JSONObject.NULL);
    }

    public w6(Context context, l2 l2Var, g5 g5Var, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l2Var, "pushRegistrationDataProvider");
        Intrinsics.checkNotNullParameter(g5Var, "sdkEnablementProvider");
        this.b = l2Var;
        this.c = g5Var;
        this.f = str;
        String cacheFileSuffix = StringUtils.getCacheFileSuffix(context, str, str2);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.user_cache.v3" + cacheFileSuffix, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…xt.MODE_PRIVATE\n        )");
        this.d = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.user_cache.push_token_store" + cacheFileSuffix, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "context.getSharedPrefere…xt.MODE_PRIVATE\n        )");
        this.e = sharedPreferences2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(String str, Object obj) {
        Object obj2;
        JSONObject jSONObjectF = f();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new l(str, obj));
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectF.put(str, obj2);
        return b(jSONObjectF);
    }

    public final synchronized void a(Gender gender) {
        String strForJsonPut;
        if (gender != null) {
            try {
                strForJsonPut = gender.forJsonPut();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            strForJsonPut = null;
        }
        c("gender", strForJsonPut);
    }

    public final synchronized boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "dateString");
        return c("dob", str);
    }

    public final synchronized void d(String str) {
        c("first_name", str);
    }

    public final synchronized void g() throws Throwable {
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, f.b, 2, (Object) null);
                this.e.edit().clear().apply();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // bo.app.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public z3 d() {
        StringUtils.ifNonEmpty(this.f, new g());
        JSONObject jSONObjectF = f();
        a(jSONObjectF);
        this.d.edit().clear().apply();
        return new z3(jSONObjectF);
    }

    public final synchronized void a(String str) {
        c("country", str);
    }

    public final synchronized void b(NotificationSubscriptionType notificationSubscriptionType) {
        String strForJsonPut;
        if (notificationSubscriptionType != null) {
            try {
                strForJsonPut = notificationSubscriptionType.forJsonPut();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            strForJsonPut = null;
        }
        c("push_subscribe", strForJsonPut);
    }

    public final synchronized void a(NotificationSubscriptionType notificationSubscriptionType) {
        String strForJsonPut;
        if (notificationSubscriptionType != null) {
            try {
                strForJsonPut = notificationSubscriptionType.forJsonPut();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            strForJsonPut = null;
        }
        c("email_subscribe", strForJsonPut);
    }

    public final synchronized void a(AttributionData attributionData) {
        JSONObject jSONObjectForJsonPut;
        if (attributionData != null) {
            try {
                jSONObjectForJsonPut = attributionData.forJsonPut();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jSONObjectForJsonPut = null;
        }
        a("ab_install_attribution", jSONObjectForJsonPut);
    }

    private final boolean b(JSONObject jSONObject) {
        if (this.c.a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, j.b, 2, (Object) null);
            return false;
        }
        this.d.edit().putString("user_cache_attributes_object", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        return true;
    }

    public final synchronized boolean a(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        return b(str, obj);
    }

    public final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "outboundJson");
        try {
            String strA = this.b.a();
            try {
                if (strA == null) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
                    return;
                } else {
                    if (Intrinsics.areEqual(strA, this.e.getString("push_token", null))) {
                        return;
                    }
                    jSONObject.put("push_token", strA);
                    return;
                }
            } catch (JSONException e2) {
                e = e2;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, c.b);
    }

    public final synchronized void f(String str) {
        c("language", str);
    }

    public final synchronized void e(String str) {
        c("home_city", str);
    }

    public final boolean b(String str, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(str, "key");
        JSONObject jSONObjectE = e();
        if (obj == null) {
            try {
                obj2 = JSONObject.NULL;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new k(str, obj));
                return false;
            }
        } else {
            obj2 = obj;
        }
        jSONObjectE.put(str, obj2);
        return c("custom", jSONObjectE);
    }

    @Override // bo.app.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(z3 z3Var, boolean z) {
        Intrinsics.checkNotNullParameter(z3Var, "outboundObject");
        JSONObject jSONObjectV = z3Var.v();
        if (z) {
            if (jSONObjectV.has("push_token")) {
                this.e.edit().putString("push_token", jSONObjectV.optString("push_token")).apply();
                return;
            }
            return;
        }
        JSONObject jSONObjectF = f();
        JSONObject jSONObjectPlus = JsonUtils.plus(jSONObjectV, jSONObjectF);
        jSONObjectPlus.remove("push_token");
        JSONObject jSONObjectOptJSONObject = jSONObjectF.optJSONObject("custom");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectV.optJSONObject("custom");
        try {
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                jSONObjectPlus.put("custom", JsonUtils.plus(jSONObjectOptJSONObject2, jSONObjectOptJSONObject));
            } else if (jSONObjectOptJSONObject != null) {
                jSONObjectPlus.put("custom", jSONObjectOptJSONObject);
            } else {
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectPlus.put("custom", jSONObjectOptJSONObject2);
                }
                this.d.edit().putString("user_cache_attributes_object", JSONObjectInstrumentation.toString(jSONObjectPlus)).apply();
            }
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, e.b);
        }
        this.d.edit().putString("user_cache_attributes_object", JSONObjectInstrumentation.toString(jSONObjectPlus)).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    public final boolean a(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "key");
        JSONObject jSONObjectF = f();
        try {
            if (jSONObject == null) {
                jSONObjectF.put(str, JSONObject.NULL);
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObjectF.optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectF.put(str, JsonUtils.plus(jSONObjectOptJSONObject, jSONObject));
                } else {
                    jSONObjectF.put(str, jSONObject);
                }
            }
            this = b(jSONObjectF);
            return this;
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new i(str, jSONObject));
            return false;
        }
    }
}
