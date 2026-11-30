package com.disney.wdpro.profile_ui.authentication;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016J\u0017\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OneIdAuthenticationDataProvider;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "identityClient", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)V", "token", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "isUserLoggedIn", "", "isSSOEnabled", "provideAccessToken", "", "provideRefreshToken", "provideAuthZJwtToken", "provideTrustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "provideGuestData", "provideAccessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "accessToken", "provideUserSwid", "secondsUntilExpiration", "", "expirationInSeconds", "(Ljava/lang/Long;)J", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneIdAuthenticationDataProvider implements AuthenticationDataProvider {

    @NotNull
    private final IdentityClient identityClient;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.authentication.OneIdAuthenticationDataProvider$provideGuestData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.authentication.OneIdAuthenticationDataProvider$provideGuestData$1", f = "OneIdAuthenticationDataProvider.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneIdAuthenticationDataProvider.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentityClient identityClient = OneIdAuthenticationDataProvider.this.identityClient;
                    this.label = 1;
                    obj = IdentityClient.getGuest$default(identityClient, false, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return GsonInstrumentation.toJson(new Gson(), (IdentityGuest) obj);
            } catch (IdentityException unused) {
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OneIdAuthenticationDataProvider(@NotNull IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        this.identityClient = identityClient;
    }

    private final IdentityToken getToken() {
        if (this.identityClient.isLoggedIn()) {
            return (IdentityToken) i.f((CoroutineContext) null, new OneIdAuthenticationDataProvider$token$1(this, null), 1, (Object) null);
        }
        return null;
    }

    private final long secondsUntilExpiration(Long expirationInSeconds) {
        if (expirationInSeconds == null) {
            return 0L;
        }
        long jLongValue = expirationInSeconds.longValue();
        long j = Constants.MILLIS_PER_SECOND;
        return (new Date(jLongValue * j).getTime() - new Date().getTime()) / j;
    }

    public boolean isSSOEnabled() {
        return false;
    }

    public boolean isUserLoggedIn() {
        return this.identityClient.isLoggedIn();
    }

    @Nullable
    public String provideAccessToken() {
        IdentityToken token = getToken();
        if (token != null) {
            return token.getAccessToken();
        }
        return null;
    }

    @Nullable
    public AccessTokenStatus provideAccessTokenStatus(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        IdentityToken token = getToken();
        if (token == null) {
            return new AccessTokenStatus(accessToken, "missing_token");
        }
        String accessToken2 = token.getAccessToken();
        Long accessTokenTTL = token.getAccessTokenTTL();
        int iLongValue = accessTokenTTL != null ? (int) accessTokenTTL.longValue() : 0;
        Long refreshTokenTTL = token.getRefreshTokenTTL();
        return new AccessTokenStatus(accessToken2, iLongValue, refreshTokenTTL != null ? (int) refreshTokenTTL.longValue() : 0, (int) secondsUntilExpiration(token.getHighTrustExpiration()), (String) null);
    }

    @Nullable
    public String provideAuthZJwtToken() {
        IdentityToken token = getToken();
        if (token != null) {
            return token.getIdToken();
        }
        return null;
    }

    @Nullable
    public String provideGuestData() {
        if (this.identityClient.isLoggedIn()) {
            return (String) i.f((CoroutineContext) null, new AnonymousClass1(null), 1, (Object) null);
        }
        return null;
    }

    @Nullable
    public String provideRefreshToken() {
        IdentityToken token = getToken();
        if (token != null) {
            return token.getRefreshToken();
        }
        return null;
    }

    @NotNull
    public TrustLevel provideTrustLevel() {
        return this.identityClient.getTrustLevel();
    }

    @Nullable
    public String provideUserSwid() {
        return this.identityClient.getGuestSwid();
    }
}
