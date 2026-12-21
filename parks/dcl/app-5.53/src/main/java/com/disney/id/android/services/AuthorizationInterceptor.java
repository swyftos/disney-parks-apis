package com.disney.id.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.RecoveryContext;
import com.disney.id.android.Token;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/id/android/services/AuthorizationInterceptor;", "Lokhttp3/Interceptor;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/GuestHandler;", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "Lcom/disney/id/android/RecoveryContext;", "recoveryContext", "Lcom/disney/id/android/RecoveryContext;", "getRecoveryContext$OneID_release", "()Lcom/disney/id/android/RecoveryContext;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/RecoveryContext;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class AuthorizationInterceptor implements Interceptor {
    private static final String TAG = AuthorizationInterceptor.class.getSimpleName();
    private final Context appContext;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public Logger logger;

    @Inject
    public RecoveryContext recoveryContext;

    public AuthorizationInterceptor(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
        OneIDDagger.getComponent().inject(this);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final RecoveryContext getRecoveryContext$OneID_release() {
        RecoveryContext recoveryContext = this.recoveryContext;
        if (recoveryContext != null) {
            return recoveryContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recoveryContext");
        return null;
    }

    public Response intercept(Interceptor.Chain chain) {
        String accessToken;
        Token token$OneID_release;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.appContext);
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        String str = null;
        if (StringsKt.equals$default(request.headers().get(AbstractCBLWebSocket.HEADER_AUTH), "replaceWithApiKey", false, 2, (Object) null)) {
            String string = defaultSharedPreferences.getString("api-key", null);
            if (string != null) {
                str = "APIKEY " + string;
            }
        } else if (StringsKt.equals$default(request.headers().get(AbstractCBLWebSocket.HEADER_AUTH), "replaceWithRecoveryToken", false, 2, (Object) null)) {
            String accessToken2 = getRecoveryContext$OneID_release().getAccessToken();
            if (accessToken2 != null) {
                str = "BEARER " + accessToken2;
            }
        } else {
            JsonElement transientToken = getGuestHandler$OneID_release().getTransientToken();
            if (transientToken == null || (asJsonObject = transientToken.getAsJsonObject()) == null || (jsonElement = asJsonObject.get(Token.ACCESS_TOKEN)) == null || (accessToken = jsonElement.getAsString()) == null) {
                Guest guest = getGuestHandler$OneID_release().get();
                accessToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessToken();
            }
            if (accessToken != null) {
                str = "BEARER " + accessToken;
            } else {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Logger.DefaultImpls.wtf$default(logger$OneID_release, str2, "Attempting to use access token for GC call but no logged in guest.  Should this call use API key?", null, 4, null);
            }
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.removeHeader(AbstractCBLWebSocket.HEADER_AUTH);
        if (str != null) {
            builderNewBuilder.header(AbstractCBLWebSocket.HEADER_AUTH, str);
        }
        Request requestBuild = OkHttp3Instrumentation.build(builderNewBuilder);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "with(...)");
        Response responseProceed = chain.proceed(requestBuild);
        String str3 = responseProceed.headers().get("api-key");
        if (str3 != null) {
            defaultSharedPreferences.edit().putString("api-key", str3).apply();
        }
        Intrinsics.checkNotNull(responseProceed);
        return responseProceed;
    }
}
