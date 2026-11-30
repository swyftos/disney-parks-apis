package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/httpclient/a;", "", "Lqm/n;", "crashHelper", "<init>", "(Lqm/n;)V", "", "eventName", "componentName", "actionType", "", "entries", "", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "clientId", "authTokenType", "ttl", "", "hasToken", "ssoEnabled", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "applicationData", "userData", "c", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "loginResponse", "loginWithRefreshToken", "a", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;Z)V", "Lqm/n;", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthenticationAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthenticationAnalyticsHelper.kt\ncom/disney/wdpro/httpclient/AuthenticationAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
public final class a {
    private final qm.n crashHelper;
    private static final String SSO_EVEN_TYPE = "SSOAction";
    private static final String EVENT_ACCOUNT_SAVE_DATA = "Account save data";
    private static final String EVENT_DELETE_ACCOUNT = "Delete Account";
    private static final String ACTION_TYPE = "actionType";
    private static final String TYPE_USER = "User";
    private static final String TYPE_SYSTEM = "System";
    private static final String COMPONENT = "component";
    private static final String COMPONENT_OAUTH = "Oauth";
    private static final String COMPONENT_ACCOUNT_MANAGER = "AccountManager";
    private static final String CLIENT_ID = "client.id";
    private static final String APP_SHORT_NAME = "appShortName";
    private static final String DID_TRIED_TO_SIGNIN = "didTriedToSignIn";
    private static final String HAS_TOKEN = "hasToken";
    private static final String SIGNEE_STATUS = "signeeStatus";
    private static final String STATUS_SIGNEDIN = "SignedIn";
    private static final String STATUS_SIGNEDOUT = "SignedOut";
    private static final String SIGNEE_STYLE = "signeeStyle";
    private static final String STYLE_SSO = "SSO";
    private static final String STYLE_MANUAL = "Manual";
    private static final String SSO_ENABLED = "ssoEnabled";
    private static final String TIME_TO_LIVE = "ttl";
    private static final String TOKEN_TYPE = "token.type";
    private static final String TOKEN_IS_VALID = "tokenIsValid";
    private static final String USER_BAD_CREDENTIALS = "userBadCredentials";
    private static final String ACCOUNT_LOCKED = "accountLocked";
    private static final String ACCOUNT_SECURITY_LOCKED = "accountSecurityLocked";
    private static final String SAVE_DATA_TYPE = "data.type";
    private static final String LOGIN_REQUEST_TYPE = "loginRequestType";
    private static final String LOGIN_WITH_REFRESH_TOKEN_REQUEST = "Login with refresh token Request";

    @Inject
    public a(qm.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.crashHelper = nVar;
    }

    private final void b(String eventName, String componentName, String actionType, Map<String, String> entries) {
        qm.l lVarD = new qm.l.a(eventName).c(COMPONENT, componentName).c(ACTION_TYPE, actionType).a(entries).d();
        qm.n nVar = this.crashHelper;
        String str = SSO_EVEN_TYPE;
        String strA = lVarD.a();
        Map<String, String> mapB = lVarD.b();
        Intrinsics.checkNotNull(mapB, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        nVar.recordCustomEvent(str, strA, mapB);
    }

    public final void a(String eventName, LoginResponse loginResponse, boolean loginWithRefreshToken) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        qm.h hVar = new qm.h(false);
        if (loginResponse != null) {
            hVar.c(DID_TRIED_TO_SIGNIN, Boolean.TRUE);
            hVar.c(TIME_TO_LIVE, loginResponse.getAccessTokenTTL());
            hVar.b(HAS_TOKEN, loginResponse.getAccessToken() != null ? 1 : 0);
            hVar.b(ACCOUNT_LOCKED, loginResponse.isAccountLocked() ? 1 : 0);
            hVar.b(ACCOUNT_SECURITY_LOCKED, loginResponse.isAccountSecurityLocked() ? 1 : 0);
            hVar.b(USER_BAD_CREDENTIALS, loginResponse.hasWrongCredentials() ? 1 : 0);
            hVar.c(LOGIN_REQUEST_TYPE, LOGIN_WITH_REFRESH_TOKEN_REQUEST);
            hVar.c(SIGNEE_STYLE, loginWithRefreshToken ? STYLE_SSO : STYLE_MANUAL);
            hVar.c(SIGNEE_STATUS, loginResponse.isAuthenticated() ? STATUS_SIGNEDIN : STATUS_SIGNEDOUT);
        }
        b(eventName, COMPONENT_OAUTH, loginWithRefreshToken ? TYPE_SYSTEM : TYPE_USER, hVar.e());
    }

    public final void c(String applicationData, String userData, boolean ssoEnabled) {
        b(EVENT_ACCOUNT_SAVE_DATA, COMPONENT_ACCOUNT_MANAGER, TYPE_SYSTEM, new qm.h(false).c(SAVE_DATA_TYPE, userData).c("com.disney.account.applications_data", applicationData).b(SSO_ENABLED, ssoEnabled ? 1 : 0).e());
    }

    public final void d(String eventName, String clientId, String authTokenType, String ttl, boolean hasToken, boolean ssoEnabled) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        int i = 0;
        qm.h hVarC = new qm.h(false).b(SSO_ENABLED, ssoEnabled ? 1 : 0).b(HAS_TOKEN, hasToken ? 1 : 0).c(CLIENT_ID, clientId).c(TOKEN_TYPE, authTokenType).c(TIME_TO_LIVE, ttl);
        String str = TOKEN_IS_VALID;
        if (ttl != null && Long.parseLong(ttl) < System.currentTimeMillis()) {
            i = 1;
        }
        b(eventName, COMPONENT_ACCOUNT_MANAGER, TYPE_SYSTEM, hVarC.b(str, i).e());
    }
}
