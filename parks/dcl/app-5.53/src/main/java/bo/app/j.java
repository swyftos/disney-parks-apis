package bo.app;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.braze.models.FeatureFlag;
import com.braze.models.IBrazeLocation;
import com.braze.models.inappmessage.MessageButton;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class j implements x1 {
    private final h1 b;
    private final JSONObject c;
    private final double d;
    private final String e;
    private final g3 f;
    private final g3 g;
    static final /* synthetic */ KProperty[] i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(j.class, "userId", "getUserId()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(j.class, AssuranceConstants.SocketURLKeys.SESSION_ID, "getSessionId()Lcom/braze/models/SessionId;", 0))};
    public static final a h = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: bo.app.j$a$a, reason: collision with other inner class name */
        static final class C0020a extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0020a(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b).put("value", this.c);
                h1 h1Var = h1.ADD_TO_CUSTOM_ATTRIBUTE_ARRAY;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class a0 extends Lambda implements Function0 {
            final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a0(long j) {
                super(0);
                this.b = j;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("d", this.b);
                h1 h1Var = h1.SESSION_END;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class b extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject(this.b);
                String string = jSONObject.getString("name");
                h1.a aVar = h1.c;
                Intrinsics.checkNotNullExpressionValue(string, "eventTypeString");
                h1 h1VarA = aVar.a(string);
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                double d = jSONObject.getDouble("time");
                String optionalString = JsonUtils.getOptionalString(jSONObject, "user_id");
                String optionalString2 = JsonUtils.getOptionalString(jSONObject, "session_id");
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "data");
                return new j(h1VarA, jSONObject2, d, this.c, optionalString, optionalString2);
            }
        }

        static final class b0 extends Lambda implements Function0 {
            final /* synthetic */ p5 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b0(p5 p5Var) {
                super(0);
                this.b = p5Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                j jVar = new j(h1.SESSION_START, (JSONObject) null, 0.0d, (String) null, 14, (DefaultConstructorMarker) null);
                jVar.a(this.b);
                return jVar;
            }
        }

        static final class c extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.CONTENT_CARDS_CLICK, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class c0 extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String[] c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c0(String str, String[] strArr) {
                super(0);
                this.b = str;
                this.c = strArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", this.b);
                String[] strArr = this.c;
                if (strArr == null) {
                    jSONObject.put("value", JSONObject.NULL);
                } else {
                    jSONObject.put("value", JsonUtils.constructJsonArray(strArr));
                }
                return new j(h1.SET_CUSTOM_ATTRIBUTE_ARRAY, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class d extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.CONTENT_CARDS_CONTROL_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class d0 extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ y5 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d0(String str, y5 y5Var) {
                super(0);
                this.b = str;
                this.c = y5Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("group_id", this.b).put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, this.c.forJsonPut());
                h1 h1Var = h1.SUBSCRIPTION_GROUP_UPDATE;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class e extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.CONTENT_CARDS_DISMISS, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class e0 extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e0(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("a", this.b).put("l", this.c);
                h1 h1Var = h1.USER_ALIAS;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class f extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.CONTENT_CARDS_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class f0 extends Lambda implements Function0 {
            public static final f0 b = new f0();

            f0() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Failed to create event";
            }
        }

        static final class g extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ BrazeProperties c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(String str, BrazeProperties brazeProperties) {
                super(0);
                this.b = str;
                this.c = brazeProperties;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("n", this.b);
                BrazeProperties brazeProperties = this.c;
                if (brazeProperties != null && brazeProperties.getSize() > 0) {
                    jSONObjectPut.put("p", this.c.forJsonPut());
                }
                h1 h1Var = h1.CUSTOM_EVENT;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class h extends Lambda implements Function0 {
            final /* synthetic */ Throwable b;
            final /* synthetic */ p5 c;
            final /* synthetic */ boolean d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(Throwable th, p5 p5Var, boolean z) {
                super(0);
                this.b = th;
                this.c = p5Var;
                this.d = z;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                String str;
                StringBuilder sb = new StringBuilder();
                sb.append("\n                original_sdk_version: 29.0.1\n                exception_class: ");
                sb.append(this.b.getClass().getName());
                sb.append("\n                available_cpus: ");
                sb.append(Runtime.getRuntime().availableProcessors());
                sb.append("\n                ");
                p5 p5Var = this.c;
                if (p5Var != null) {
                    str = "session_id: " + p5Var;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append("\n                ");
                sb.append(j.h.a(this.b));
                sb.append("\n            ");
                JSONObject jSONObjectPut = new JSONObject().put("e", StringsKt.trimIndent(sb.toString()));
                if (!this.d) {
                    jSONObjectPut.put("nop", true);
                }
                h1 h1Var = h1.INTERNAL_ERROR;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class i extends Lambda implements Function0 {
            final /* synthetic */ FeatureFlag b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            i(FeatureFlag featureFlag) {
                super(0);
                this.b = featureFlag;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("fid", this.b.getId()).put("fts", this.b.getTrackingString$android_sdk_base_release());
                h1 h1Var = h1.FEATURE_FLAG_IMPRESSION_EVENT;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: renamed from: bo.app.j$a$j, reason: collision with other inner class name */
        static final class C0021j extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0021j(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.NEWS_FEED_CARD_CLICK, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class k extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            k(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(h1.NEWS_FEED_CARD_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class l extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            l(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("geo_id", this.b).put("event_type", this.c);
                h1 h1Var = h1.GEOFENCE;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class m extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            m(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.INAPP_MESSAGE_BUTTON_CLICK, j.h.h(this.b, this.c), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class n extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ MessageButton c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            n(String str, MessageButton messageButton) {
                super(0);
                this.b = str;
                this.c = messageButton;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.INAPP_MESSAGE_BUTTON_CLICK, j.h.h(this.b, this.c.getStringId()), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class o extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            o(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.INAPP_MESSAGE_CLICK, a.a(j.h, this.b, (String) null, 2, (Object) null), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class p extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.INAPP_MESSAGE_CONTROL_IMPRESSION, a.a(j.h, this.b, (String) null, 2, (Object) null), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class q extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            q(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.INAPP_MESSAGE_IMPRESSION, a.a(j.h, this.b, (String) null, 2, (Object) null), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class r extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            r(String str, int i) {
                super(0);
                this.b = str;
                this.c = i;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b).put("value", this.c);
                h1 h1Var = h1.INCREMENT;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class s extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            s(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("n", this.b);
                h1 h1Var = h1.INTERNAL;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class t extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ double c;
            final /* synthetic */ double d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            t(String str, double d, double d2) {
                super(0);
                this.b = str;
                this.c = d;
                this.d = d2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b).put("latitude", this.c).put("longitude", this.d);
                h1 h1Var = h1.LOCATION_CUSTOM_ATTRIBUTE_ADD;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class u extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            u(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b);
                h1 h1Var = h1.LOCATION_CUSTOM_ATTRIBUTE_REMOVE;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class v extends Lambda implements Function0 {
            final /* synthetic */ IBrazeLocation b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            v(IBrazeLocation iBrazeLocation) {
                super(0);
                this.b = iBrazeLocation;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() {
                return new j(h1.LOCATION_RECORDED, (JSONObject) this.b.forJsonPut(), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class w extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ JSONObject c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            w(String str, JSONObject jSONObject) {
                super(0);
                this.b = str;
                this.c = jSONObject;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b).put("value", this.c);
                h1 h1Var = h1.NESTED_CUSTOM_ATTRIBUTE_MERGE;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class x extends Lambda implements Function0 {
            final /* synthetic */ BrazeProperties b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ BigDecimal e;
            final /* synthetic */ int f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            x(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i) {
                super(0);
                this.b = brazeProperties;
                this.c = str;
                this.d = str2;
                this.e = bigDecimal;
                this.f = i;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str = this.c;
                String str2 = this.d;
                BigDecimal bigDecimal = this.e;
                int i = this.f;
                jSONObject.put("pid", str);
                jSONObject.put(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, str2);
                jSONObject.put("p", s3.a(bigDecimal).doubleValue());
                jSONObject.put("q", i);
                BrazeProperties brazeProperties = this.b;
                if (brazeProperties != null && brazeProperties.getSize() > 0) {
                    jSONObject.put("pr", this.b.forJsonPut());
                }
                return new j(h1.PURCHASE, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class y extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            y(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("cid", this.b).put("a", this.c);
                h1 h1Var = h1.PUSH_STORY_PAGE_CLICK;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        static final class z extends Lambda implements Function0 {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            z(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("key", this.b).put("value", this.c);
                h1 h1Var = h1.REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY;
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "eventData");
                return new j(h1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x1 a(String str, BrazeProperties brazeProperties) {
            Intrinsics.checkNotNullParameter(str, "eventName");
            return a(new g(str, brazeProperties));
        }

        public final x1 b(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new d(str));
        }

        public final x1 c(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new e(str));
        }

        public final x1 d(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new f(str));
        }

        public final x1 e(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new C0021j(str));
        }

        public final x1 f(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new k(str));
        }

        public final x1 g(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "alias");
            Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
            return a(new e0(str, str2));
        }

        public final x1 h(String str) {
            Intrinsics.checkNotNullParameter(str, "triggerId");
            return a(new p(str));
        }

        public final x1 i(String str) {
            Intrinsics.checkNotNullParameter(str, "triggerId");
            return a(new q(str));
        }

        public final x1 j(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            return a(new s(str));
        }

        public final x1 k(String str) {
            return a(new u(str));
        }

        private a() {
        }

        public final x1 a(String str, String str2, BigDecimal bigDecimal, int i2, BrazeProperties brazeProperties) {
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(str2, "currencyCode");
            Intrinsics.checkNotNullParameter(bigDecimal, PushTemplateConstants.CatalogItemKeys.PRICE);
            return a(new x(brazeProperties, str, str2, bigDecimal, i2));
        }

        public final x1 b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "serializedEvent");
            Intrinsics.checkNotNullParameter(str2, "uniqueIdentifier");
            return a(new b(str, str2));
        }

        public final x1 c(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "eventType");
            return a(new l(str, str2));
        }

        public final x1 d(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "triggerId");
            Intrinsics.checkNotNullParameter(str2, "buttonId");
            return a(new m(str, str2));
        }

        public final x1 e(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "campaignId");
            Intrinsics.checkNotNullParameter(str2, "pageId");
            return a(new y(str, str2));
        }

        public final x1 f(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            return a(new z(str, str2));
        }

        public final x1 g(String str) {
            Intrinsics.checkNotNullParameter(str, "triggerId");
            return a(new o(str));
        }

        public final JSONObject h(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (str != null && str.length() != 0) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                jSONObject.put("trigger_ids", jSONArray);
            }
            if (str2 != null && str2.length() != 0) {
                jSONObject.put("bid", str2);
            }
            return jSONObject;
        }

        public final x1 a(IBrazeLocation iBrazeLocation) {
            Intrinsics.checkNotNullParameter(iBrazeLocation, "location");
            return a(new v(iBrazeLocation));
        }

        public final x1 a(Throwable th, p5 p5Var, boolean z2) {
            Intrinsics.checkNotNullParameter(th, "throwable");
            return a(new h(th, p5Var, z2));
        }

        public final x1 a(String str) {
            Intrinsics.checkNotNullParameter(str, "cardId");
            return a(new c(str));
        }

        public final x1 a(String str, MessageButton messageButton) {
            Intrinsics.checkNotNullParameter(str, "triggerId");
            Intrinsics.checkNotNullParameter(messageButton, "messageButton");
            return a(new n(str, messageButton));
        }

        public final x1 a() {
            return j("feed_displayed");
        }

        public final x1 a(FeatureFlag featureFlag) {
            Intrinsics.checkNotNullParameter(featureFlag, "ff");
            return a(new i(featureFlag));
        }

        public final x1 a(String str, int i2) {
            Intrinsics.checkNotNullParameter(str, "customUserAttributeKey");
            return a(new r(str, i2));
        }

        public final x1 a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            return a(new C0020a(str, str2));
        }

        public final x1 a(String str, String[] strArr) {
            Intrinsics.checkNotNullParameter(str, "key");
            return a(new c0(str, strArr));
        }

        public final x1 a(p5 p5Var) {
            Intrinsics.checkNotNullParameter(p5Var, AssuranceConstants.SocketURLKeys.SESSION_ID);
            return a(new b0(p5Var));
        }

        public final x1 a(long j) {
            return a(new a0(j));
        }

        public final x1 a(String str, double d2, double d3) {
            Intrinsics.checkNotNullParameter(str, "key");
            return a(new t(str, d2, d3));
        }

        public final x1 a(String str, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            return a(new w(str, jSONObject));
        }

        public final x1 a(String str, y5 y5Var) {
            Intrinsics.checkNotNullParameter(str, "subscriptionGroupId");
            Intrinsics.checkNotNullParameter(y5Var, "subscriptionGroupStatus");
            return a(new d0(str, y5Var));
        }

        public final String a(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "throwable");
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
            return StringsKt.take(string, 5000);
        }

        public static /* synthetic */ JSONObject a(a aVar, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            return aVar.h(str, str2);
        }

        private final x1 a(Function0 function0) {
            try {
                return (x1) function0.invoke();
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, f0.b);
                return null;
            }
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Caught exception creating Braze event json";
        }
    }

    public j(h1 h1Var, JSONObject jSONObject, double d, String str) {
        Intrinsics.checkNotNullParameter(h1Var, "type");
        Intrinsics.checkNotNullParameter(jSONObject, "data");
        Intrinsics.checkNotNullParameter(str, "uniqueIdentifier");
        this.b = h1Var;
        this.c = jSONObject;
        this.d = d;
        this.e = str;
        this.f = new g3();
        this.g = new g3();
        if (h1Var == h1.UNKNOWN) {
            throw new IllegalArgumentException("Event type cannot be unknown.");
        }
    }

    @Override // bo.app.x1
    public final h1 a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(t(), ((j) obj).t());
    }

    public int hashCode() {
        return t().hashCode();
    }

    @Override // bo.app.x1
    public boolean m() {
        return this.b == h1.INTERNAL_ERROR && q().optBoolean("nop", false);
    }

    @Override // bo.app.x1
    public JSONObject q() {
        return this.c;
    }

    @Override // bo.app.x1
    public final p5 s() {
        return (p5) this.g.getValue(this, i[1]);
    }

    @Override // bo.app.x1
    public String t() {
        return this.e;
    }

    public String toString() {
        return f();
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.b.forJsonPut());
            jSONObject.put("data", q());
            jSONObject.put("time", v());
            String strW = w();
            if (strW != null && strW.length() != 0) {
                jSONObject.put("user_id", w());
            }
            p5 p5VarS = s();
            if (p5VarS != null) {
                jSONObject.put("session_id", p5VarS.forJsonPut());
            }
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, b.b);
            return jSONObject;
        }
    }

    public double v() {
        return this.d;
    }

    public final String w() {
        return (String) this.f.getValue(this, i[0]);
    }

    @Override // bo.app.x1
    public final void a(String str) {
        this.f.setValue(this, i[0], str);
    }

    @Override // bo.app.x1
    public final void a(p5 p5Var) {
        this.g.setValue(this, i[1], p5Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ j(h1 h1Var, JSONObject jSONObject, double d, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        JSONObject jSONObject2 = (i2 & 2) != 0 ? new JSONObject() : jSONObject;
        double dNowInSecondsPrecise = (i2 & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d;
        if ((i2 & 8) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
        }
        this(h1Var, jSONObject2, dNowInSecondsPrecise, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(h1 h1Var, JSONObject jSONObject, double d, String str, String str2, String str3) {
        this(h1Var, jSONObject, d, str);
        Intrinsics.checkNotNullParameter(h1Var, "eventType");
        Intrinsics.checkNotNullParameter(jSONObject, "eventData");
        Intrinsics.checkNotNullParameter(str, "uniqueIdentifier");
        a(str2);
        a(str3 != null ? p5.d.a(str3) : null);
    }
}
