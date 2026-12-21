package com.disney.wdpro.httpclient;

import com.disney.wdpro.analytics.AnalyticsContextDataBuilder;
import com.disney.wdpro.analytics.AnalyticsModel;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class AuthenticationAnalyticsHelper {
    private CrashHelper crashHelper;
    private final String SSO_EVEN_TYPE = "SSOAction";
    private final String EVENT_ACCOUNT_SAVE_DATA = "Account save data";
    private final String EVENT_DELETE_ACCOUNT = "Delete Account";
    private final String ACTION_TYPE = "actionType";
    private final String TYPE_USER = "User";
    private final String TYPE_SYSTEM = "System";
    private final String COMPONENT = "component";
    private final String COMPONENT_OAUTH = "Oauth";
    private final String COMPONENT_ACCOUNT_MANAGER = "AccountManager";
    private final String CLIENT_ID = "client.id";
    private final String APP_SHORT_NAME = "appShortName";
    private final String DID_TRIED_TO_SIGNIN = "didTriedToSignIn";
    private final String HAS_TOKEN = "hasToken";
    private final String SIGNEE_STATUS = "signeeStatus";
    private final String STATUS_SIGNEDIN = "SignedIn";
    private final String STATUS_SIGNEDOUT = "SignedOut";
    private final String SIGNEE_STYLE = "signeeStyle";
    private final String STYLE_SSO = "SSO";
    private final String STYLE_MANUAL = "Manual";
    private final String SSO_ENABLED = "ssoEnabled";
    private final String TIME_TO_LIVE = "ttl";
    private final String TOKEN_TYPE = "token.type";
    private final String TOKEN_IS_VALID = "tokenIsValid";
    private final String USER_BAD_CREDENTIALS = "userBadCredentials";
    private final String ACCOUNT_LOCKED = "accountLocked";
    private final String ACCOUNT_SECURITY_LOCKED = "accountSecurityLocked";
    private final String SAVE_DATA_TYPE = "data.type";
    private final String LOGIN_REQUEST_TYPE = "loginRequestType";
    private final String LOGIN_WITH_REFRESH_TOKEN_REQUEST = "Login with refresh token Request";

    @Inject
    public AuthenticationAnalyticsHelper(CrashHelper crashHelper) {
        this.crashHelper = crashHelper;
    }

    private void recordEvent(String str, String str2, String str3, Map<String, String> map) {
        AnalyticsModel analyticsModelBuild = new AnalyticsModel.Builder(str).addContextEntry("component", str2).addContextEntry("actionType", str3).addContextEntries(map).build();
        this.crashHelper.recordCustomEvent("SSOAction", analyticsModelBuild.getAction(), new HashMap(analyticsModelBuild.getAnalyticsContext()));
    }

    public void recordTokenEvent(String str, String str2, String str3, String str4, boolean z, boolean z2) {
        int i = 0;
        AnalyticsContextDataBuilder analyticsContextDataBuilderAddEntry = new AnalyticsContextDataBuilder(false).addEntry("ssoEnabled", z2 ? 1 : 0).addEntry("hasToken", z ? 1 : 0).addEntry("client.id", str2).addEntry("token.type", str3).addEntry("ttl", str4);
        if (str4 != null && Long.parseLong(str4) < System.currentTimeMillis()) {
            i = 1;
        }
        recordEvent(str, "AccountManager", "System", analyticsContextDataBuilderAddEntry.addEntry("tokenIsValid", i).buildMap());
    }

    public void recordSaveAccountDataEvent(String str, String str2, boolean z) {
        recordEvent("Account save data", "AccountManager", "System", new AnalyticsContextDataBuilder(false).addEntry("data.type", str2).addEntry("com.disney.account.applications_data", str).addEntry("ssoEnabled", z ? 1 : 0).buildMap());
    }

    public void recordAuthManagerEvent(String str, LoginResponse loginResponse, boolean z) {
        AnalyticsContextDataBuilder analyticsContextDataBuilder = new AnalyticsContextDataBuilder(false);
        if (loginResponse != null) {
            analyticsContextDataBuilder.addEntry("didTriedToSignIn", Boolean.TRUE).addEntry("ttl", loginResponse.getAccessTokenTTL()).addEntry("hasToken", loginResponse.getAccessToken() != null ? 1 : 0).addEntry("accountLocked", loginResponse.isAccountLocked() ? 1 : 0).addEntry("accountSecurityLocked", loginResponse.isAccountSecurityLocked() ? 1 : 0).addEntry("userBadCredentials", loginResponse.hasWrongCredentials() ? 1 : 0).addEntry("loginRequestType", "Login with refresh token Request").addEntry("signeeStyle", z ? "SSO" : "Manual").addEntry("signeeStatus", loginResponse.isAuthenticated() ? "SignedIn" : "SignedOut");
        }
        recordEvent(str, "Oauth", z ? "System" : "User", analyticsContextDataBuilder.buildMap());
    }
}
