package com.disney.id.android.tracker;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OneIDTrackerEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\bJ\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bN¨\u0006O"}, d2 = {"Lcom/disney/id/android/tracker/EventAction;", "", LightboxActivity.ACTION_NAME_EXTRA, "", "throttle", "Lcom/disney/id/android/tracker/Tracker$Throttle;", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/tracker/Tracker$Throttle;)V", "getActionName", "()Ljava/lang/String;", "throttleAmount", "API_BEGIN_RECOVERY", "API_COMPLETE_RECOVERY", "API_GET_EDITABLE_PROFILE_FIELDS", "API_GET_GUEST", "API_GET_GUESTFLOW", "API_GET_GUEST_SYNC", "API_GET_IDENTITYFLOWCONFIG", "API_GET_INLINE_NEWSLETTERS", "API_GET_LOGGED_IN_STATUS", "API_GET_REGISTER_FLOW_CONFIG", "API_GET_SITECONFIG", "API_GET_SWID", "API_GET_TOKEN", "API_GET_TRUST_STATE_STATUS", "API_GET_UNID", "API_GET_UNID_ASYNC", "API_GET_PASSWORD_SCORE", "API_INIT", "API_LAUNCH_EMAIL_VERIFICATION", "API_LAUNCH_IDENTITYFLOW", "API_LAUNCH_LOGIN", "API_LAUNCH_NEWSLETTERS", "API_LAUNCH_PROFILE", "API_LAUNCH_REAUTH", "API_LAUNCH_REGISTRATION", "API_LOGIN", "API_LOGOUT", "API_REGISTER", "API_RESOLVE_PPU", "API_SET_DEFAULT_OPTIONS", "API_SET_DELEGATE", "API_SET_EDITABLE_PROFILE_FIELDS", "API_SET_INLINE_NEWSLETTERS", "API_UPDATE_MARKETING", "API_VALIDATE_OTP", "EVENT_CREATE", "EVENT_EXTERNAL_LINK", "EVENT_INITIALIZED", "EVENT_LAUNCH_EXPIRED_SESSION", "EVENT_LAUNCH_PPU", "EVENT_LOGIN", "LOG_BIOMETRIC_CHECK", "LOG_BIOMETRIC_OPTOUT", "LOG_BIOMETRIC_WEAK", "LOG_CLEAR_STORAGE", "LOG_ERROR_RESUME_COROUTINE", "LOG_EXTERNAL_REFRESH", "LOG_GET_BUNDLE", "LOG_GET_CONFIG_CACHED", "LOG_GET_CONFIG_DATA", "LOG_INSTALL", "LOG_INSTANTIATE_WEBVIEW", "LOG_LIGHTBOX_CLOSE", "LOG_LIGHTBOX_TIMEOUT", "LOG_MIGRATE", "SERVICE_CLICKBACK_CHANGE_PASSWORD", "SERVICE_DOWNLOAD_BUNDLE", "SERVICE_DOWNLOAD_CONFIG", "SERVICE_GUESTFLOW", "SERVICE_LOGIN", "SERVICE_LOGIN_RECOVERY", "SERVICE_LOGOUT", "SERVICE_OTP_REDEEM", "SERVICE_REFRESH_GUEST", "SERVICE_REFRESH_TOKEN", "SERVICE_REGISTER", "SERVICE_OTP_RECOVERY", "SERVICE_UPDATE_GUEST", "SERVICE_UPDATE_MARKETING", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum EventAction {
    API_BEGIN_RECOVERY("api:begin:recovery", Tracker.Throttle.NONE),
    API_COMPLETE_RECOVERY("api:complete:recovery", Tracker.Throttle.NONE),
    API_GET_EDITABLE_PROFILE_FIELDS("api:get:editableprofilefields", Tracker.Throttle.NONE),
    API_GET_GUEST("api:get:guest", Tracker.Throttle.HIGH),
    API_GET_GUESTFLOW("api:get:guestflow", Tracker.Throttle.NONE),
    API_GET_GUEST_SYNC("api:get:guest:sync", Tracker.Throttle.HIGH),
    API_GET_IDENTITYFLOWCONFIG("api:get:identityflowconfig", Tracker.Throttle.NONE),
    API_GET_INLINE_NEWSLETTERS("api:get:inlinenewsletters", Tracker.Throttle.NONE),
    API_GET_LOGGED_IN_STATUS("api:get:loggedinstatus", Tracker.Throttle.HIGH),
    API_GET_REGISTER_FLOW_CONFIG("api:get:registerflowconfig", Tracker.Throttle.NONE),
    API_GET_SITECONFIG("api:get:siteconfig", Tracker.Throttle.NONE),
    API_GET_SWID("api:get:swid", Tracker.Throttle.HIGH),
    API_GET_TOKEN("api:get:token", Tracker.Throttle.NORMAL),
    API_GET_TRUST_STATE_STATUS("api:get:truststatestatus", Tracker.Throttle.HIGH),
    API_GET_UNID("api:get:unid", Tracker.Throttle.NORMAL),
    API_GET_UNID_ASYNC("api:get:unid:async", Tracker.Throttle.NORMAL),
    API_GET_PASSWORD_SCORE("api:get:passwordscore", Tracker.Throttle.HIGH),
    API_INIT("api:init", Tracker.Throttle.NONE),
    API_LAUNCH_EMAIL_VERIFICATION("api:launch:emailverification", Tracker.Throttle.NONE),
    API_LAUNCH_IDENTITYFLOW("api:launch:identityflow", Tracker.Throttle.NONE),
    API_LAUNCH_LOGIN("api:launch:login", Tracker.Throttle.NONE),
    API_LAUNCH_NEWSLETTERS("api:launch:newsletters", Tracker.Throttle.NONE),
    API_LAUNCH_PROFILE("api:launch:profile", Tracker.Throttle.NONE),
    API_LAUNCH_REAUTH("api:launch:reauth", Tracker.Throttle.NONE),
    API_LAUNCH_REGISTRATION("api:launch:registration", Tracker.Throttle.NONE),
    API_LOGIN("api:login", Tracker.Throttle.NONE),
    API_LOGOUT("api:logout", Tracker.Throttle.NONE),
    API_REGISTER("api:register", Tracker.Throttle.NONE),
    API_RESOLVE_PPU("api:resolve:ppu", Tracker.Throttle.NONE),
    API_SET_DEFAULT_OPTIONS("api:set:defaultoptions", Tracker.Throttle.HIGH),
    API_SET_DELEGATE("api:set:delegate", Tracker.Throttle.HIGH),
    API_SET_EDITABLE_PROFILE_FIELDS("api:set:editableprofilefields", Tracker.Throttle.NONE),
    API_SET_INLINE_NEWSLETTERS("api:set:inlinenewsletters", Tracker.Throttle.NONE),
    API_UPDATE_MARKETING("api:update:marketing", Tracker.Throttle.NONE),
    API_VALIDATE_OTP("api:validate:otp", Tracker.Throttle.NONE),
    EVENT_CREATE("event:create", Tracker.Throttle.NONE),
    EVENT_EXTERNAL_LINK("event:externallink", Tracker.Throttle.NONE),
    EVENT_INITIALIZED("event:initialized", Tracker.Throttle.NORMAL),
    EVENT_LAUNCH_EXPIRED_SESSION("event:launch:expiredsession", Tracker.Throttle.NONE),
    EVENT_LAUNCH_PPU("event:launch:ppu", Tracker.Throttle.NONE),
    EVENT_LOGIN("event:login", Tracker.Throttle.NONE),
    LOG_BIOMETRIC_CHECK("log:biometric:check", Tracker.Throttle.NONE),
    LOG_BIOMETRIC_OPTOUT("log:biometric:optout", Tracker.Throttle.NONE),
    LOG_BIOMETRIC_WEAK("log:biometric:weak", Tracker.Throttle.NONE),
    LOG_CLEAR_STORAGE("log:clear:storage", Tracker.Throttle.NONE),
    LOG_ERROR_RESUME_COROUTINE("log:error:resumecoroutine", Tracker.Throttle.NONE),
    LOG_EXTERNAL_REFRESH("log:external:refresh", Tracker.Throttle.NONE),
    LOG_GET_BUNDLE("log:get:bundle", Tracker.Throttle.NORMAL),
    LOG_GET_CONFIG_CACHED("log:get:config:cached", Tracker.Throttle.NORMAL),
    LOG_GET_CONFIG_DATA("log:get:config:data", Tracker.Throttle.NORMAL),
    LOG_INSTALL("log:install", Tracker.Throttle.NONE),
    LOG_INSTANTIATE_WEBVIEW("log:instantiate:webview", Tracker.Throttle.NONE),
    LOG_LIGHTBOX_CLOSE("log:lightbox:close", Tracker.Throttle.NONE),
    LOG_LIGHTBOX_TIMEOUT("log:lightbox:timeout", Tracker.Throttle.NONE),
    LOG_MIGRATE("log:migrate", Tracker.Throttle.NONE),
    SERVICE_CLICKBACK_CHANGE_PASSWORD("service:clickback:changepassword", Tracker.Throttle.NONE),
    SERVICE_DOWNLOAD_BUNDLE("service:download:bundle", Tracker.Throttle.NORMAL),
    SERVICE_DOWNLOAD_CONFIG("service:download:config", Tracker.Throttle.NORMAL),
    SERVICE_GUESTFLOW("service:guestflow", Tracker.Throttle.NONE),
    SERVICE_LOGIN("service:login", Tracker.Throttle.NONE),
    SERVICE_LOGIN_RECOVERY("service:login:recovery", Tracker.Throttle.NONE),
    SERVICE_LOGOUT("service:logout", Tracker.Throttle.NONE),
    SERVICE_OTP_REDEEM("service:otpredeem", Tracker.Throttle.NONE),
    SERVICE_REFRESH_GUEST("service:refresh:guest", Tracker.Throttle.NONE),
    SERVICE_REFRESH_TOKEN("service:refresh:token", Tracker.Throttle.NONE),
    SERVICE_REGISTER("service:register", Tracker.Throttle.NONE),
    SERVICE_OTP_RECOVERY("service:otprecovery", Tracker.Throttle.NONE),
    SERVICE_UPDATE_GUEST("service:update:guest", Tracker.Throttle.NONE),
    SERVICE_UPDATE_MARKETING("service:update:marketing", Tracker.Throttle.NONE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String actionName;
    private final Tracker.Throttle throttle;

    public static EnumEntries<EventAction> getEntries() {
        return $ENTRIES;
    }

    EventAction(String str, Tracker.Throttle throttle) {
        this.actionName = str;
        this.throttle = throttle;
    }

    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: throttleAmount, reason: from getter */
    public final Tracker.Throttle getThrottle() {
        return this.throttle;
    }
}
