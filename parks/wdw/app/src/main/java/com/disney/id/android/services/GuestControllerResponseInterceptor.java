package com.disney.id.android.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Session;
import com.disney.id.android.core.utilities.IdentityServerTimeHolder;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.lightbox.OneIDWebView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import im0.a;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/id/android/services/GuestControllerResponseInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Request;", "request", "Lokhttp3/Response;", "response", "validateResponse", "(Lokhttp3/Request;Lokhttp3/Response;)Lokhttp3/Response;", C4Constants.LogDomain.DEFAULT, "keyErrorCategory", "Lorg/json/JSONArray;", "errors", "Lorg/json/JSONObject;", "keyError", "(Ljava/lang/String;Lorg/json/JSONArray;)Lorg/json/JSONObject;", "Lokhttp3/Interceptor$Chain;", "chain", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lim0/a;", "Lcom/disney/id/android/Session;", "session", "Lim0/a;", "getSession$OneID_release", "()Lim0/a;", "setSession$OneID_release", "(Lim0/a;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nHTTPInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HTTPInterceptors.kt\ncom/disney/id/android/services/GuestControllerResponseInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1#2:296\n*E\n"})
public final class GuestControllerResponseInterceptor implements Interceptor {

    @Inject
    public a<Session> session;

    @Inject
    public Tracker tracker;

    public GuestControllerResponseInterceptor() {
        OneIDDagger.getComponent().inject(this);
    }

    private final JSONObject keyError(String keyErrorCategory, JSONArray errors) throws JSONException {
        if (errors != null) {
            int length = errors.length();
            for (int i = 0; i < length; i++) {
                Object obj = errors.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (Intrinsics.areEqual(JSONExtensionsKt.getStringSafely(jSONObject, "category"), keyErrorCategory)) {
                    return jSONObject;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[Catch: JSONException -> 0x00a5, TryCatch #0 {JSONException -> 0x00a5, blocks: (B:10:0x002c, B:12:0x0039, B:14:0x0041, B:16:0x0049, B:18:0x0055, B:20:0x005d, B:22:0x0065, B:24:0x006e, B:26:0x0076, B:28:0x008b, B:30:0x0091), top: B:42:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    private final Response validateResponse(Request request, Response response) {
        ResponseBody responseBodyBody;
        String stringSafely;
        String strHeader;
        String conversationId$OneID_release;
        String strHeader2;
        if (response.body() == null || ((responseBodyBody = response.body()) != null && responseBodyBody.contentLength() == 0)) {
            ResponseBody responseBodyBody2 = response.body();
            ResponseBody responseBodyCreate = ResponseBody.create(responseBodyBody2 != null ? responseBodyBody2.contentType() : null, "{}");
            Response.Builder builderNewBuilder = response.newBuilder();
            return (builderNewBuilder == null ? builderNewBuilder.body(responseBodyCreate) : OkHttp3Instrumentation.body(builderNewBuilder, responseBodyCreate)).build();
        }
        ResponseBody responseBodyPeekBody = response.peekBody(OneIDWebView.SHOW_PAGE_REQUEST_CODE);
        Intrinsics.checkNotNullExpressionValue(responseBodyPeekBody, "peekBody(...)");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(responseBodyPeekBody.string()).optJSONObject("error");
            if (jSONObjectOptJSONObject != null && (stringSafely = JSONExtensionsKt.getStringSafely(jSONObjectOptJSONObject, "keyCategory")) != null) {
                if (Intrinsics.areEqual(stringSafely, OneIDTrackerEvent.ERROR_CATEGORY_GUEST_BLOCKED)) {
                    strHeader = request.header("replaceWithConversationId");
                    if (strHeader != null || (strHeader2 = request.header("deleteMe")) == null) {
                        conversationId$OneID_release = null;
                    } else {
                        Tracker tracker$OneID_release = getTracker$OneID_release();
                        Intrinsics.checkNotNull(strHeader);
                        Intrinsics.checkNotNull(strHeader2);
                        OneIDTrackerEvent event = tracker$OneID_release.getEvent(new TrackerEventKey(strHeader, strHeader2));
                        if (event != null) {
                            conversationId$OneID_release = event.getConversationId$OneID_release();
                        } else {
                            conversationId$OneID_release = null;
                        }
                    }
                    Object obj = getSession$OneID_release().get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Session.DefaultImpls.end$default((Session) obj, null, conversationId$OneID_release, 1, null);
                } else {
                    JSONObject jSONObjectKeyError = keyError(stringSafely, jSONObjectOptJSONObject.optJSONArray("errors"));
                    if (Intrinsics.areEqual(jSONObjectKeyError != null ? JSONExtensionsKt.getStringSafely(jSONObjectKeyError, SensitiveDataObfuscator.SharedKeys.CODE) : null, OneIDTrackerEvent.ERROR_CODE_AUTHORIZATION_INVALID_REFRESH_TOKEN)) {
                        strHeader = request.header("replaceWithConversationId");
                        if (strHeader != null) {
                            conversationId$OneID_release = null;
                        } else {
                            conversationId$OneID_release = null;
                        }
                        Object obj2 = getSession$OneID_release().get();
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        Session.DefaultImpls.end$default((Session) obj2, null, conversationId$OneID_release, 1, null);
                    }
                }
            }
            return response;
        } catch (JSONException unused) {
            return null;
        }
    }

    @NotNull
    public final a<Session> getSession$OneID_release() {
        a<Session> aVar = this.session;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    @NotNull
    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws InterruptedException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        for (int i = 0; i < 3; i++) {
            Intrinsics.checkNotNull(request);
            Intrinsics.checkNotNullExpressionValue(responseProceed, "element");
            Response responseValidateResponse = validateResponse(request, responseProceed);
            if (responseValidateResponse != null) {
                return responseValidateResponse;
            }
            Thread.sleep(IdentityServerTimeHolder.ANCHOR_REFRESH_THRESHOLD_MILLIS);
            responseProceed = chain.proceed(request);
        }
        Intrinsics.checkNotNullExpressionValue(responseProceed, "element");
        return responseProceed;
    }

    public final void setSession$OneID_release(@NotNull a<Session> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.session = aVar;
    }

    public final void setTracker$OneID_release(@NotNull Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }
}
