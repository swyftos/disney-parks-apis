package com.disney.id.android.telemetry;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.lightbox.LightboxActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'API_GENERATE_MAGIC_LINK' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes32.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\\\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010`\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_¨\u0006a"}, d2 = {"Lcom/disney/id/android/telemetry/EventAction;", C4Constants.LogDomain.DEFAULT, LightboxActivity.ACTION_NAME_EXTRA, C4Constants.LogDomain.DEFAULT, "throttle", "Lcom/disney/id/android/telemetry/Throttle;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/telemetry/Throttle;)V", "getActionName", "()Ljava/lang/String;", "API_GENERATE_MAGIC_LINK", "API_GET_CONSENT_TOKEN", "API_GET_EDITABLE_PROFILE_FIELDS", "API_GET_GUEST", "API_GET_INLINE_NEWSLETTERS", "API_GET_MOBILE_PHONE_NUMBER", "API_GET_SWID", "API_GET_TOKEN", "API_INITIALIZE", "API_IS_LOGGED_IN", "API_LAUNCH_EMAIL_VERIFICATION", "API_LAUNCH_IDENTITYFLOW", "API_LAUNCH_LOGIN", "API_LAUNCH_NEWSLETTERS", "API_LAUNCH_PROFILE", "API_LAUNCH_REAUTH", "API_LOGOUT", "API_SET_DEFAULT_OPTIONS", "API_SET_EDITABLE_PROFILE_FIELDS", "API_SET_INLINE_NEWSLETTERS", "EVENT_EXTERNAL_LINK", "EVENT_LAUNCH_EMAIL_VERIFICATION", "EVENT_LAUNCH_IDENTITYFLOW", "EVENT_LAUNCH_LOGIN", "EVENT_LAUNCH_NEWSLETTERS", "EVENT_LAUNCH_PPU", "EVENT_LAUNCH_PROFILE", "EVENT_LAUNCH_REAUTH", "EVENT_POW_EXECUTE", "EVENT_RECAPTCHA_EXECUTE", "EVENT_RECAPTCHA_INIT", "LOG_ADD_ACCOUNT", "LOG_ADD_ACCOUNT_LISTENER", "LOG_BIOMETRIC_ATTEMPT", "LOG_BIOMETRIC_OPTOUT", "LOG_BIOMETRIC_WEAK", "LOG_CLEAR_STORAGE", "LOG_GET_ACCOUNT", "LOG_GET_CONFIG_DATA", "LOG_GET_USER_DATA", "LOG_INSTALL", "LOG_MIGRATE_SDK", "LOG_MIGRATE_TOKEN", "LOG_OIDC_LOGIN", "LOG_OIDC_REGISTER", "LOG_TOKEN_CLAIM_ANOMALY", "LOG_SET_USER_DATA", "SERVICE_AUTHORIZE", "SERVICE_CHECK_AUTHORIZATION", "SERVICE_CONSENT_TOKEN", "SERVICE_DSL_POST_FLOW", "SERVICE_DOWNLOAD_CONFIG", "SERVICE_EXCHANGE_SSO_TOKEN", "SERVICE_EXCHANGE_TOKEN", "SERVICE_FINISH_AUTHORIZE", "SERVICE_GET_GUEST", "SERVICE_LOGIN", "SERVICE_LOGOUT", "SERVICE_LOGOUT_EVERYWHERE", "SERVICE_MIGRATE_TOKEN", "SERVICE_REFRESH_GUEST", "SERVICE_REDEEM_AUTHENTICATED_OTP", "SERVICE_REDEEM_SMS_OTP_FOR_VERIFY_MOBILE", "SERVICE_REDEEM_UNAUTHENTICATED_OTP", "SERVICE_REFRESH_TOKEN", "SERVICE_REGISTER", "SERVICE_REGISTER_DEVICE", "SERVICE_UPDATE_GUEST", "SERVICE_UPDATE_MARKETING", "SERVICE_UPDATE_PASSWORD", "SESSION_PROVIDER_SET_SESSION", "TOKEN_PROVIDER_GET_GRANT", "TOKEN_PROVIDER_GET_PROVIDER_TOKEN", "TOKEN_PROVIDER_SET_DEVICE", "TOKEN_PROVIDER_REFRESH_TOKEN", "TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN", "TOKEN_PROVIDER_RESET_GRANT", "USER_ENRICH_DISCARDED_AFTER_CLEAR", "USER_MIGRATION_COMPLETED", "USER_MIGRATION_FAILED", "UX_PROXY_BACK", "UX_PROXY_DONE", "UX_PROXY_NEXT", "UX_PROXY_ROADBLOCK", "UX_PROXY_SEMANTIC_ACTION", "UX_PROXY_SHOW", "throttleAmount", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EventAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventAction[] $VALUES;
    public static final EventAction API_GENERATE_MAGIC_LINK;
    public static final EventAction API_GET_CONSENT_TOKEN;
    public static final EventAction API_GET_EDITABLE_PROFILE_FIELDS;
    public static final EventAction API_GET_GUEST;
    public static final EventAction API_GET_INLINE_NEWSLETTERS;
    public static final EventAction API_GET_MOBILE_PHONE_NUMBER;
    public static final EventAction API_GET_SWID;
    public static final EventAction API_GET_TOKEN;
    public static final EventAction API_INITIALIZE;
    public static final EventAction API_IS_LOGGED_IN;
    public static final EventAction API_LAUNCH_EMAIL_VERIFICATION;
    public static final EventAction API_LAUNCH_IDENTITYFLOW;
    public static final EventAction API_LAUNCH_LOGIN;
    public static final EventAction API_LAUNCH_NEWSLETTERS;
    public static final EventAction API_LAUNCH_PROFILE;
    public static final EventAction API_LAUNCH_REAUTH;
    public static final EventAction API_LOGOUT;
    public static final EventAction API_SET_DEFAULT_OPTIONS;
    public static final EventAction API_SET_EDITABLE_PROFILE_FIELDS;
    public static final EventAction API_SET_INLINE_NEWSLETTERS;
    public static final EventAction EVENT_EXTERNAL_LINK;
    public static final EventAction EVENT_LAUNCH_EMAIL_VERIFICATION;
    public static final EventAction EVENT_LAUNCH_IDENTITYFLOW;
    public static final EventAction EVENT_LAUNCH_LOGIN;
    public static final EventAction EVENT_LAUNCH_NEWSLETTERS;
    public static final EventAction EVENT_LAUNCH_PPU;
    public static final EventAction EVENT_LAUNCH_PROFILE;
    public static final EventAction EVENT_LAUNCH_REAUTH;
    public static final EventAction EVENT_POW_EXECUTE;
    public static final EventAction EVENT_RECAPTCHA_EXECUTE;
    public static final EventAction EVENT_RECAPTCHA_INIT;
    public static final EventAction LOG_ADD_ACCOUNT;
    public static final EventAction LOG_ADD_ACCOUNT_LISTENER;
    public static final EventAction LOG_BIOMETRIC_ATTEMPT;
    public static final EventAction LOG_BIOMETRIC_OPTOUT;
    public static final EventAction LOG_BIOMETRIC_WEAK;
    public static final EventAction LOG_CLEAR_STORAGE;
    public static final EventAction LOG_GET_ACCOUNT;
    public static final EventAction LOG_GET_CONFIG_DATA;
    public static final EventAction LOG_GET_USER_DATA;
    public static final EventAction LOG_INSTALL;
    public static final EventAction LOG_MIGRATE_SDK;
    public static final EventAction LOG_MIGRATE_TOKEN;
    public static final EventAction LOG_OIDC_LOGIN;
    public static final EventAction LOG_OIDC_REGISTER;
    public static final EventAction LOG_SET_USER_DATA;
    public static final EventAction LOG_TOKEN_CLAIM_ANOMALY;
    public static final EventAction SERVICE_AUTHORIZE;
    public static final EventAction SERVICE_CHECK_AUTHORIZATION;
    public static final EventAction SERVICE_CONSENT_TOKEN;
    public static final EventAction SERVICE_DOWNLOAD_CONFIG;
    public static final EventAction SERVICE_DSL_POST_FLOW;
    public static final EventAction SERVICE_EXCHANGE_SSO_TOKEN;
    public static final EventAction SERVICE_EXCHANGE_TOKEN;
    public static final EventAction SERVICE_FINISH_AUTHORIZE;
    public static final EventAction SERVICE_GET_GUEST;
    public static final EventAction SERVICE_LOGIN;
    public static final EventAction SERVICE_LOGOUT;
    public static final EventAction SERVICE_LOGOUT_EVERYWHERE;
    public static final EventAction SERVICE_MIGRATE_TOKEN;
    public static final EventAction SERVICE_REDEEM_AUTHENTICATED_OTP;
    public static final EventAction SERVICE_REDEEM_SMS_OTP_FOR_VERIFY_MOBILE;
    public static final EventAction SERVICE_REDEEM_UNAUTHENTICATED_OTP;
    public static final EventAction SERVICE_REFRESH_GUEST;
    public static final EventAction SERVICE_REFRESH_TOKEN;
    public static final EventAction SERVICE_REGISTER;
    public static final EventAction SERVICE_REGISTER_DEVICE;
    public static final EventAction SERVICE_UPDATE_GUEST;
    public static final EventAction SERVICE_UPDATE_MARKETING;
    public static final EventAction SERVICE_UPDATE_PASSWORD;
    public static final EventAction SESSION_PROVIDER_SET_SESSION;
    public static final EventAction TOKEN_PROVIDER_GET_GRANT;
    public static final EventAction TOKEN_PROVIDER_GET_PROVIDER_TOKEN;
    public static final EventAction TOKEN_PROVIDER_REFRESH_TOKEN;
    public static final EventAction TOKEN_PROVIDER_RESET_GRANT;
    public static final EventAction TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN;
    public static final EventAction TOKEN_PROVIDER_SET_DEVICE;
    public static final EventAction USER_ENRICH_DISCARDED_AFTER_CLEAR;
    public static final EventAction USER_MIGRATION_COMPLETED;
    public static final EventAction USER_MIGRATION_FAILED;
    public static final EventAction UX_PROXY_BACK;
    public static final EventAction UX_PROXY_DONE;
    public static final EventAction UX_PROXY_NEXT;
    public static final EventAction UX_PROXY_ROADBLOCK;
    public static final EventAction UX_PROXY_SEMANTIC_ACTION;
    public static final EventAction UX_PROXY_SHOW;

    @NotNull
    private final String actionName;

    @NotNull
    private final Throttle throttle;

    private static final /* synthetic */ EventAction[] $values() {
        return new EventAction[]{API_GENERATE_MAGIC_LINK, API_GET_CONSENT_TOKEN, API_GET_EDITABLE_PROFILE_FIELDS, API_GET_GUEST, API_GET_INLINE_NEWSLETTERS, API_GET_MOBILE_PHONE_NUMBER, API_GET_SWID, API_GET_TOKEN, API_INITIALIZE, API_IS_LOGGED_IN, API_LAUNCH_EMAIL_VERIFICATION, API_LAUNCH_IDENTITYFLOW, API_LAUNCH_LOGIN, API_LAUNCH_NEWSLETTERS, API_LAUNCH_PROFILE, API_LAUNCH_REAUTH, API_LOGOUT, API_SET_DEFAULT_OPTIONS, API_SET_EDITABLE_PROFILE_FIELDS, API_SET_INLINE_NEWSLETTERS, EVENT_EXTERNAL_LINK, EVENT_LAUNCH_EMAIL_VERIFICATION, EVENT_LAUNCH_IDENTITYFLOW, EVENT_LAUNCH_LOGIN, EVENT_LAUNCH_NEWSLETTERS, EVENT_LAUNCH_PPU, EVENT_LAUNCH_PROFILE, EVENT_LAUNCH_REAUTH, EVENT_POW_EXECUTE, EVENT_RECAPTCHA_EXECUTE, EVENT_RECAPTCHA_INIT, LOG_ADD_ACCOUNT, LOG_ADD_ACCOUNT_LISTENER, LOG_BIOMETRIC_ATTEMPT, LOG_BIOMETRIC_OPTOUT, LOG_BIOMETRIC_WEAK, LOG_CLEAR_STORAGE, LOG_GET_ACCOUNT, LOG_GET_CONFIG_DATA, LOG_GET_USER_DATA, LOG_INSTALL, LOG_MIGRATE_SDK, LOG_MIGRATE_TOKEN, LOG_OIDC_LOGIN, LOG_OIDC_REGISTER, LOG_TOKEN_CLAIM_ANOMALY, LOG_SET_USER_DATA, SERVICE_AUTHORIZE, SERVICE_CHECK_AUTHORIZATION, SERVICE_CONSENT_TOKEN, SERVICE_DSL_POST_FLOW, SERVICE_DOWNLOAD_CONFIG, SERVICE_EXCHANGE_SSO_TOKEN, SERVICE_EXCHANGE_TOKEN, SERVICE_FINISH_AUTHORIZE, SERVICE_GET_GUEST, SERVICE_LOGIN, SERVICE_LOGOUT, SERVICE_LOGOUT_EVERYWHERE, SERVICE_MIGRATE_TOKEN, SERVICE_REFRESH_GUEST, SERVICE_REDEEM_AUTHENTICATED_OTP, SERVICE_REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, SERVICE_REDEEM_UNAUTHENTICATED_OTP, SERVICE_REFRESH_TOKEN, SERVICE_REGISTER, SERVICE_REGISTER_DEVICE, SERVICE_UPDATE_GUEST, SERVICE_UPDATE_MARKETING, SERVICE_UPDATE_PASSWORD, SESSION_PROVIDER_SET_SESSION, TOKEN_PROVIDER_GET_GRANT, TOKEN_PROVIDER_GET_PROVIDER_TOKEN, TOKEN_PROVIDER_SET_DEVICE, TOKEN_PROVIDER_REFRESH_TOKEN, TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN, TOKEN_PROVIDER_RESET_GRANT, USER_ENRICH_DISCARDED_AFTER_CLEAR, USER_MIGRATION_COMPLETED, USER_MIGRATION_FAILED, UX_PROXY_BACK, UX_PROXY_DONE, UX_PROXY_NEXT, UX_PROXY_ROADBLOCK, UX_PROXY_SEMANTIC_ACTION, UX_PROXY_SHOW};
    }

    static {
        Throttle throttle = Throttle.NONE;
        API_GENERATE_MAGIC_LINK = new EventAction("API_GENERATE_MAGIC_LINK", 0, "api:generate:magiclink", throttle);
        API_GET_CONSENT_TOKEN = new EventAction("API_GET_CONSENT_TOKEN", 1, "api:get:consenttoken", throttle);
        API_GET_EDITABLE_PROFILE_FIELDS = new EventAction("API_GET_EDITABLE_PROFILE_FIELDS", 2, "api:get:ppc", throttle);
        API_GET_GUEST = new EventAction("API_GET_GUEST", 3, "api:get:guest", throttle);
        API_GET_INLINE_NEWSLETTERS = new EventAction("API_GET_INLINE_NEWSLETTERS", 4, "api:get:inlinenewsletters", throttle);
        API_GET_MOBILE_PHONE_NUMBER = new EventAction("API_GET_MOBILE_PHONE_NUMBER", 5, "api:get:mobilephonenumber", throttle);
        API_GET_SWID = new EventAction("API_GET_SWID", 6, "api:get:swid", throttle);
        API_GET_TOKEN = new EventAction("API_GET_TOKEN", 7, "api:get:token", throttle);
        API_INITIALIZE = new EventAction("API_INITIALIZE", 8, "api:initialize", throttle);
        API_IS_LOGGED_IN = new EventAction("API_IS_LOGGED_IN", 9, "api:isloggedin", throttle);
        API_LAUNCH_EMAIL_VERIFICATION = new EventAction("API_LAUNCH_EMAIL_VERIFICATION", 10, "api:launch:emailverification", throttle);
        API_LAUNCH_IDENTITYFLOW = new EventAction("API_LAUNCH_IDENTITYFLOW", 11, "api:launch:identityflow", throttle);
        API_LAUNCH_LOGIN = new EventAction("API_LAUNCH_LOGIN", 12, "api:launch:login", throttle);
        API_LAUNCH_NEWSLETTERS = new EventAction("API_LAUNCH_NEWSLETTERS", 13, "api:launch:newsletters", throttle);
        API_LAUNCH_PROFILE = new EventAction("API_LAUNCH_PROFILE", 14, "api:launch:profile", throttle);
        API_LAUNCH_REAUTH = new EventAction("API_LAUNCH_REAUTH", 15, "api:launch:reauth", throttle);
        API_LOGOUT = new EventAction("API_LOGOUT", 16, "api:logout", throttle);
        API_SET_DEFAULT_OPTIONS = new EventAction("API_SET_DEFAULT_OPTIONS", 17, "api:set:defaultoptions", throttle);
        API_SET_EDITABLE_PROFILE_FIELDS = new EventAction("API_SET_EDITABLE_PROFILE_FIELDS", 18, "api:set:ppc", throttle);
        API_SET_INLINE_NEWSLETTERS = new EventAction("API_SET_INLINE_NEWSLETTERS", 19, "api:set:inlinenewsletters", throttle);
        EVENT_EXTERNAL_LINK = new EventAction("EVENT_EXTERNAL_LINK", 20, "event:externallink", throttle);
        EVENT_LAUNCH_EMAIL_VERIFICATION = new EventAction("EVENT_LAUNCH_EMAIL_VERIFICATION", 21, "event:launch:emailverification", throttle);
        EVENT_LAUNCH_IDENTITYFLOW = new EventAction("EVENT_LAUNCH_IDENTITYFLOW", 22, "event:launch:identityflow", throttle);
        EVENT_LAUNCH_LOGIN = new EventAction("EVENT_LAUNCH_LOGIN", 23, "event:launch:login", throttle);
        EVENT_LAUNCH_NEWSLETTERS = new EventAction("EVENT_LAUNCH_NEWSLETTERS", 24, "event:launch:newsletters", throttle);
        EVENT_LAUNCH_PPU = new EventAction("EVENT_LAUNCH_PPU", 25, "event:launch:ppu", throttle);
        EVENT_LAUNCH_PROFILE = new EventAction("EVENT_LAUNCH_PROFILE", 26, "event:launch:profile", throttle);
        EVENT_LAUNCH_REAUTH = new EventAction("EVENT_LAUNCH_REAUTH", 27, "event:launch:reauth", throttle);
        EVENT_POW_EXECUTE = new EventAction("EVENT_POW_EXECUTE", 28, "event:pow:execute", throttle);
        EVENT_RECAPTCHA_EXECUTE = new EventAction("EVENT_RECAPTCHA_EXECUTE", 29, "event:recaptcha:execute", throttle);
        EVENT_RECAPTCHA_INIT = new EventAction("EVENT_RECAPTCHA_INIT", 30, "event:recaptcha:init", throttle);
        LOG_ADD_ACCOUNT = new EventAction("LOG_ADD_ACCOUNT", 31, "log:add:accountmanager:account", throttle);
        LOG_ADD_ACCOUNT_LISTENER = new EventAction("LOG_ADD_ACCOUNT_LISTENER", 32, "log:add:accountmanager:accountlistener", throttle);
        LOG_BIOMETRIC_ATTEMPT = new EventAction("LOG_BIOMETRIC_ATTEMPT", 33, "log:biometric:attempt", throttle);
        LOG_BIOMETRIC_OPTOUT = new EventAction("LOG_BIOMETRIC_OPTOUT", 34, "log:biometric:optout", throttle);
        LOG_BIOMETRIC_WEAK = new EventAction("LOG_BIOMETRIC_WEAK", 35, "log:biometric:weak", throttle);
        LOG_CLEAR_STORAGE = new EventAction("LOG_CLEAR_STORAGE", 36, "log:clear:storage", throttle);
        LOG_GET_ACCOUNT = new EventAction("LOG_GET_ACCOUNT", 37, "log:get:accountmanager:account", throttle);
        LOG_GET_CONFIG_DATA = new EventAction("LOG_GET_CONFIG_DATA", 38, "log:get:config:data", throttle);
        LOG_GET_USER_DATA = new EventAction("LOG_GET_USER_DATA", 39, "log:get:accountmanager:userdata", throttle);
        LOG_INSTALL = new EventAction("LOG_INSTALL", 40, "log:install", throttle);
        LOG_MIGRATE_SDK = new EventAction("LOG_MIGRATE_SDK", 41, "log:migrate:sdk", throttle);
        LOG_MIGRATE_TOKEN = new EventAction("LOG_MIGRATE_TOKEN", 42, "log:migrate:token", throttle);
        LOG_OIDC_LOGIN = new EventAction("LOG_OIDC_LOGIN", 43, "log:oidc:login", throttle);
        LOG_OIDC_REGISTER = new EventAction("LOG_OIDC_REGISTER", 44, "log:oidc:register", throttle);
        LOG_TOKEN_CLAIM_ANOMALY = new EventAction("LOG_TOKEN_CLAIM_ANOMALY", 45, "log:token:claimanomaly", Throttle.NORMAL);
        LOG_SET_USER_DATA = new EventAction("LOG_SET_USER_DATA", 46, "log:set:accountmanager:userdata", throttle);
        SERVICE_AUTHORIZE = new EventAction("SERVICE_AUTHORIZE", 47, "service:authorize", throttle);
        SERVICE_CHECK_AUTHORIZATION = new EventAction("SERVICE_CHECK_AUTHORIZATION", 48, "service:checkauthorization", throttle);
        SERVICE_CONSENT_TOKEN = new EventAction("SERVICE_CONSENT_TOKEN", 49, "service:consenttoken", throttle);
        SERVICE_DSL_POST_FLOW = new EventAction("SERVICE_DSL_POST_FLOW", 50, "service:dsl:post:flow", throttle);
        SERVICE_DOWNLOAD_CONFIG = new EventAction("SERVICE_DOWNLOAD_CONFIG", 51, "service:download:config", throttle);
        SERVICE_EXCHANGE_SSO_TOKEN = new EventAction("SERVICE_EXCHANGE_SSO_TOKEN", 52, "service:exchange:ssotoken", throttle);
        SERVICE_EXCHANGE_TOKEN = new EventAction("SERVICE_EXCHANGE_TOKEN", 53, "service:exchange:token", throttle);
        SERVICE_FINISH_AUTHORIZE = new EventAction("SERVICE_FINISH_AUTHORIZE", 54, "service:finish:authorize", throttle);
        SERVICE_GET_GUEST = new EventAction("SERVICE_GET_GUEST", 55, "service:get:guest", throttle);
        SERVICE_LOGIN = new EventAction("SERVICE_LOGIN", 56, "service:login", throttle);
        SERVICE_LOGOUT = new EventAction("SERVICE_LOGOUT", 57, "service:logout", throttle);
        SERVICE_LOGOUT_EVERYWHERE = new EventAction("SERVICE_LOGOUT_EVERYWHERE", 58, "service:logout:everywhere", throttle);
        SERVICE_MIGRATE_TOKEN = new EventAction("SERVICE_MIGRATE_TOKEN", 59, "service:migrate:token", throttle);
        SERVICE_REFRESH_GUEST = new EventAction("SERVICE_REFRESH_GUEST", 60, "service:refresh:guest", throttle);
        SERVICE_REDEEM_AUTHENTICATED_OTP = new EventAction("SERVICE_REDEEM_AUTHENTICATED_OTP", 61, "service:redeem:authenticatedotp", throttle);
        SERVICE_REDEEM_SMS_OTP_FOR_VERIFY_MOBILE = new EventAction("SERVICE_REDEEM_SMS_OTP_FOR_VERIFY_MOBILE", 62, "service:redeem:smsotpforverifymobile", throttle);
        SERVICE_REDEEM_UNAUTHENTICATED_OTP = new EventAction("SERVICE_REDEEM_UNAUTHENTICATED_OTP", 63, "service:redeem:unauthenticatedotp", throttle);
        SERVICE_REFRESH_TOKEN = new EventAction("SERVICE_REFRESH_TOKEN", 64, "service:refresh:token", throttle);
        SERVICE_REGISTER = new EventAction("SERVICE_REGISTER", 65, "service:register", throttle);
        SERVICE_REGISTER_DEVICE = new EventAction("SERVICE_REGISTER_DEVICE", 66, "service:registerdevice", throttle);
        SERVICE_UPDATE_GUEST = new EventAction("SERVICE_UPDATE_GUEST", 67, "service:update:guest", throttle);
        SERVICE_UPDATE_MARKETING = new EventAction("SERVICE_UPDATE_MARKETING", 68, "service:update:marketing", throttle);
        SERVICE_UPDATE_PASSWORD = new EventAction("SERVICE_UPDATE_PASSWORD", 69, "service:update:password", throttle);
        SESSION_PROVIDER_SET_SESSION = new EventAction("SESSION_PROVIDER_SET_SESSION", 70, "sessionprovider:set:session", throttle);
        TOKEN_PROVIDER_GET_GRANT = new EventAction("TOKEN_PROVIDER_GET_GRANT", 71, "tokenprovider:get:grant", throttle);
        TOKEN_PROVIDER_GET_PROVIDER_TOKEN = new EventAction("TOKEN_PROVIDER_GET_PROVIDER_TOKEN", 72, "tokenprovider:get:providertoken", throttle);
        TOKEN_PROVIDER_SET_DEVICE = new EventAction("TOKEN_PROVIDER_SET_DEVICE", 73, "tokenprovider:set:device", throttle);
        TOKEN_PROVIDER_REFRESH_TOKEN = new EventAction("TOKEN_PROVIDER_REFRESH_TOKEN", 74, "tokenprovider:refresh:token", throttle);
        TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN = new EventAction("TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN", 75, "tokenprovider:set:authenticatedtoken", throttle);
        TOKEN_PROVIDER_RESET_GRANT = new EventAction("TOKEN_PROVIDER_RESET_GRANT", 76, "tokenprovider:reset:grant", throttle);
        USER_ENRICH_DISCARDED_AFTER_CLEAR = new EventAction("USER_ENRICH_DISCARDED_AFTER_CLEAR", 77, "user:enrich:discardedafterclear", throttle);
        USER_MIGRATION_COMPLETED = new EventAction("USER_MIGRATION_COMPLETED", 78, "user:migration:completed", throttle);
        USER_MIGRATION_FAILED = new EventAction("USER_MIGRATION_FAILED", 79, "user:migration:failed", throttle);
        UX_PROXY_BACK = new EventAction("UX_PROXY_BACK", 80, "uxproxy:flowcontrol:back", throttle);
        UX_PROXY_DONE = new EventAction("UX_PROXY_DONE", 81, "uxproxy:flowcontrol:done", throttle);
        UX_PROXY_NEXT = new EventAction("UX_PROXY_NEXT", 82, "uxproxy:flowcontrol:next", throttle);
        UX_PROXY_ROADBLOCK = new EventAction("UX_PROXY_ROADBLOCK", 83, "uxproxy:roadblock", throttle);
        UX_PROXY_SEMANTIC_ACTION = new EventAction("UX_PROXY_SEMANTIC_ACTION", 84, "uxproxy:semanticaction", throttle);
        UX_PROXY_SHOW = new EventAction("UX_PROXY_SHOW", 85, "uxproxy:show", throttle);
        EventAction[] eventActionArr$values = $values();
        $VALUES = eventActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eventActionArr$values);
    }

    private EventAction(String str, int i, String str2, Throttle throttle) {
        super(str, i);
        this.actionName = str2;
        this.throttle = throttle;
    }

    @NotNull
    public static EnumEntries<EventAction> getEntries() {
        return $ENTRIES;
    }

    public static EventAction valueOf(String str) {
        return (EventAction) Enum.valueOf(EventAction.class, str);
    }

    public static EventAction[] values() {
        return (EventAction[]) $VALUES.clone();
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
    }

    @NotNull
    /* JADX INFO: renamed from: throttleAmount, reason: from getter */
    public final Throttle getThrottle() {
        return this.throttle;
    }
}
