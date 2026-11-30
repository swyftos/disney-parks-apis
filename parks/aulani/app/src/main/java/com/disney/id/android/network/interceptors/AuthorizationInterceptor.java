package com.disney.id.android.network.interceptors;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.session.Session;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: AuthorizationInterceptor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001%B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/id/android/network/interceptors/AuthorizationInterceptor;", "Lokhttp3/Interceptor;", "sessionProvider", "Ljavax/inject/Provider;", "Lcom/disney/id/android/session/Session;", "<init>", "(Ljavax/inject/Provider;)V", "guestHolder", "Lcom/disney/id/android/core/guest/GuestHolder;", "getGuestHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/guest/GuestHolder;", "setGuestHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/guest/GuestHolder;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "isRefreshTokenRequest", "", "request", "Lokhttp3/Request;", "addAuthorizationHeader", "isAccessTokenValid", "token", "Lcom/disney/id/android/core/token/Token;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AuthorizationInterceptor implements Interceptor {
    private static final String BEARER_PREFIX = "BEARER";
    public static final String DEVICE_ID_HEADER = "Device-ID";
    public static final String DEVICE_TOKEN_HEADER = "X-Disney-Identity-Device-Token";
    private static final String HEADER_NAME_AUTHORIZATION = "Authorization";
    private static final String TAG = "AuthorizationInterceptor";

    @Inject
    public RegisteredDeviceHolder deviceHolder;

    @Inject
    public GuestHolder guestHolder;
    private Provider<Session> sessionProvider;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    public AuthorizationInterceptor(Provider<Session> provider) {
        Intrinsics.checkNotNullParameter(provider, "sessionProvider");
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this.sessionProvider = provider;
    }

    public final GuestHolder getGuestHolder$IdentitySDK_release() {
        GuestHolder guestHolder = this.guestHolder;
        if (guestHolder != null) {
            return guestHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHolder");
        return null;
    }

    public final void setGuestHolder$IdentitySDK_release(GuestHolder guestHolder) {
        Intrinsics.checkNotNullParameter(guestHolder, "<set-?>");
        this.guestHolder = guestHolder;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final RegisteredDeviceHolder getDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.deviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceHolder");
        return null;
    }

    public final void setDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        RegisteredDevice registeredDevice = getDeviceHolder$IdentitySDK_release().get();
        if (registeredDevice != null) {
            builderNewBuilder.addHeader("Device-ID", registeredDevice.getDeviceId());
            builderNewBuilder.addHeader("X-Disney-Identity-Device-Token", registeredDevice.getAssertion());
        }
        Request requestBuild = !(builderNewBuilder instanceof Request.Builder) ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder);
        if (!isRefreshTokenRequest(requestBuild)) {
            requestBuild = addAuthorizationHeader(requestBuild);
        }
        return chain.proceed(requestBuild);
    }

    private final boolean isRefreshTokenRequest(Request request) {
        return StringsKt.endsWith$default(request.url().toString(), "/token", false, 2, (Object) null) && StringsKt.contains$default(request.toString(), "refresh_token", false, 2, (Object) null);
    }

    private final Request addAuthorizationHeader(Request request) {
        String str;
        Guest guest = getGuestHolder$IdentitySDK_release().get();
        String str2 = null;
        Token token = guest != null ? guest.getToken() : null;
        if (token != null) {
            if (isAccessTokenValid(token)) {
                str = "BEARER " + token.getAccessToken();
            } else {
                str = (String) BuildersKt.runBlocking$default((CoroutineContext) null, new AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1(this, null), 1, (Object) null);
            }
            str2 = str;
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.removeHeader("Authorization");
        if (str2 != null) {
            builderNewBuilder.header("Authorization", str2);
        }
        return !(builderNewBuilder instanceof Request.Builder) ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder);
    }

    private final boolean isAccessTokenValid(Token token) {
        return ((token.getCreatedAt() + token.getExpiresIn()) * ((long) 1000)) - System.currentTimeMillis() > ((long) (((double) (token.getExpiresIn() * 1000)) * 0.1d));
    }
}
