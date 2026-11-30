package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.c;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003\u0019\u001a\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "", "Lcom/disney/wdpro/httpclient/l;", "client", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "authConfig", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/httpclient/authentication/AuthConfig;)V", "", CreditCardViewModel.CLIENT_ID, "Lorg/json/JSONObject;", "publicAuthentication", "(Ljava/lang/String;)Lorg/json/JSONObject;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "refreshToken", "jwtValue", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "loginWithRefreshToken", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "PublicAuthenticationInterceptor", "LoginWithRefreshTokenRequest", "LoginRequest", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthenticationApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthenticationApiClient.kt\ncom/disney/wdpro/httpclient/authentication/AuthenticationApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class AuthenticationApiClient {

    @NotNull
    private final AuthConfig authConfig;

    @NotNull
    private final AuthEnvironment authEnvironment;

    @NotNull
    private final l client;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient$LoginRequest;", "", "loginValue", "", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class LoginRequest {

        @Nullable
        private final String loginValue;

        @Nullable
        private final String password;

        public LoginRequest(@Nullable String str, @Nullable String str2) {
            this.loginValue = str;
            this.password = str2;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient$LoginWithRefreshTokenRequest;", "", "refreshToken", "", "<init>", "(Ljava/lang/String;)V", "getRefreshToken", "()Ljava/lang/String;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoginWithRefreshTokenRequest {

        @Nullable
        private final String refreshToken;

        public LoginWithRefreshTokenRequest(@Nullable String str) {
            this.refreshToken = str;
        }

        @Nullable
        public final String getRefreshToken() {
            return this.refreshToken;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient$PublicAuthenticationInterceptor;", "Lcom/disney/wdpro/httpclient/c;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "", CreditCardViewModel.CLIENT_ID, "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljava/lang/String;)V", "authenticationType", "requesterSwid", "getToken", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PublicAuthenticationInterceptor extends c {

        @NotNull
        private final String clientId;
        final /* synthetic */ AuthenticationApiClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PublicAuthenticationInterceptor(@NotNull AuthenticationApiClient authenticationApiClient, @NotNull AuthenticationManager authenticationManager, String str) {
            super(authenticationManager, "com.disney.android.public", null, null, 8, null);
            Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
            Intrinsics.checkNotNullParameter(str, CreditCardViewModel.CLIENT_ID);
            this.this$0 = authenticationApiClient;
            this.clientId = str;
        }

        @Override // com.disney.wdpro.httpclient.c
        @Nullable
        protected String getToken(@NotNull String authenticationType, @Nullable String requesterSwid) throws AuthenticatorException {
            Intrinsics.checkNotNullParameter(authenticationType, "authenticationType");
            try {
                String strPeekAuthToken = getAuthenticationManager().peekAuthToken(this.clientId, authenticationType);
                return strPeekAuthToken == null ? getAuthenticationManager().getPublicToken(this.clientId) : strPeekAuthToken;
            } catch (Exception e) {
                throw new AuthenticatorException(e);
            }
        }

        @Override // com.disney.wdpro.httpclient.f0
        public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
            super.interceptException(iOException);
        }

        @Override // com.disney.wdpro.httpclient.f0
        public /* bridge */ /* synthetic */ void responseBodyEnd() {
            super.responseBodyEnd();
        }

        @Override // com.disney.wdpro.httpclient.f0
        public /* bridge */ /* synthetic */ void responseBodyStart() {
            super.responseBodyStart();
        }
    }

    @Inject
    public AuthenticationApiClient(@NotNull l lVar, @NotNull AuthEnvironment authEnvironment, @NotNull AuthConfig authConfig) {
        Intrinsics.checkNotNullParameter(lVar, "client");
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnvironment");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        this.client = lVar;
        this.authEnvironment = authEnvironment;
        this.authConfig = authConfig;
    }

    @Nullable
    public final LoginResponse loginWithRefreshToken(@NotNull AuthenticationManager authenticationManager, @NotNull String clientId, @Nullable String refreshToken, @Nullable String jwtValue) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        l.d dVarY = this.client.i(this.authEnvironment.getProfileServiceBaseUrl(), LoginResponse.class).f("v4/clients").g(clientId).f("guests/login/refreshToken").m().r(LoginResponse.class).p(new LoginWithRefreshTokenRequest(refreshToken)).y(new h.a());
        PublicAuthenticationInterceptor publicAuthenticationInterceptor = new PublicAuthenticationInterceptor(this, authenticationManager, clientId);
        dVarY.x(publicAuthenticationInterceptor);
        dVarY.z(publicAuthenticationInterceptor);
        if (jwtValue != null) {
            dVarY.u("generateJwt", jwtValue);
        }
        return (LoginResponse) dVarY.i().c();
    }

    @Nullable
    public final JSONObject publicAuthentication(@Nullable String clientId) throws JSONException, IOException {
        return (JSONObject) this.client.i(this.authEnvironment.getAuthzServiceUrl(), JSONObject.class).g(CreditCardViewModel.SESSION_TOKEN).p("grant_type=assertion&assertion_type=public&client_id=" + clientId).n().y(new h.b()).i().c();
    }
}
