package bo.app;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.twilio.voice.EventKeys;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final e l = new e(null);
    private final JSONObject a;
    private final Map b;
    private final z c;
    private final IInAppMessage d;
    private final List e;
    private final j5 f;
    private final List g;
    private final JSONArray h;
    private final String i;
    private final JSONArray j;
    private final p2 k;

    static final class a extends Lambda implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered Exception processing Content Cards response: " + d.this.h();
        }
    }

    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Found " + d.this.k().size() + " triggered actions in server response.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got server config: " + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    /* JADX INFO: renamed from: bo.app.d$d, reason: collision with other inner class name */
    static final class C0066d extends Lambda implements Function0 {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0066d(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered Exception processing server config: " + this.b;
        }
    }

    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p2 a(JSONObject jsonObject, a2 request) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(request, "request");
            String optionalString = JsonUtils.getOptionalString(jsonObject, "error");
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("auth_error");
            if (jSONObjectOptJSONObject != null) {
                return new e5(request, jSONObjectOptJSONObject.optInt(EventKeys.ERROR_CODE_KEY, -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject, "reason"), optionalString);
            }
            if (Intrinsics.areEqual(optionalString, "invalid_api_key")) {
                return new h3(optionalString, request);
            }
            if (optionalString != null) {
                return new g(optionalString, request);
            }
            return null;
        }

        private e() {
        }
    }

    public d(Pair responseData, a2 request, z1 brazeManager) {
        z zVar;
        j5 j5Var;
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(brazeManager, "brazeManager");
        JSONObject jSONObject = (JSONObject) responseData.getFirst();
        this.a = jSONObject;
        this.b = (Map) responseData.getSecond();
        this.h = jSONObject.optJSONArray("feature_flags");
        this.j = jSONObject.optJSONArray("feed");
        p2 p2VarA = l.a(jSONObject, request);
        this.k = p2VarA;
        if (p2VarA == null && (request instanceof b0)) {
            try {
                zVar = new z(jSONObject);
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e2, new a());
                zVar = null;
            }
        } else {
            zVar = null;
        }
        this.c = zVar;
        List listA = p6.a.a(this.a.optJSONArray("triggers"), brazeManager);
        this.e = listA;
        if (listA != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new b(), 2, (Object) null);
        }
        JSONObject jSONObjectOptJSONObject = this.a.optJSONObject(ConfigurationDownloader.CONFIG_CACHE_NAME);
        if (jSONObjectOptJSONObject != null) {
            try {
                j5Var = new j5(jSONObjectOptJSONObject);
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new c(jSONObjectOptJSONObject), 2, (Object) null);
                } catch (Exception e3) {
                    e = e3;
                    BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e, new C0066d(jSONObjectOptJSONObject));
                }
            } catch (Exception e4) {
                e = e4;
                j5Var = null;
            }
        } else {
            j5Var = null;
        }
        this.f = j5Var;
        this.d = p6.a.a(this.a.optJSONObject("templated_message"), brazeManager);
        JSONArray jSONArrayOptJSONArray = this.a.optJSONArray("geofences");
        this.g = jSONArrayOptJSONArray != null ? com.braze.support.e.a(jSONArrayOptJSONArray) : null;
        this.i = request instanceof r0 ? JsonUtils.getOptionalString(this.a, "mite") : null;
    }

    public final z a() {
        return this.c;
    }

    public final String b() {
        return this.i;
    }

    public final p2 c() {
        return this.k;
    }

    public final JSONArray d() {
        return this.h;
    }

    public final JSONArray e() {
        return this.j;
    }

    public final List f() {
        return this.g;
    }

    public final Map g() {
        return this.b;
    }

    public final JSONObject h() {
        return this.a;
    }

    public final j5 i() {
        return this.f;
    }

    public final IInAppMessage j() {
        return this.d;
    }

    public final List k() {
        return this.e;
    }
}
