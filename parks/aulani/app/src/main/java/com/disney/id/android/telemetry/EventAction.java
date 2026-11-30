package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TelemetryEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010.\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006/"}, d2 = {"Lcom/disney/id/android/telemetry/EventAction;", "", LightboxActivity.ACTION_NAME_EXTRA, "", "throttle", "Lcom/disney/id/android/telemetry/Throttle;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/telemetry/Throttle;)V", "getActionName", "()Ljava/lang/String;", "API_GET_CONSENT_TOKEN", "API_GET_GUEST", "API_GET_INLINE_NEWSLETTERS", "API_GET_SWID", "API_GET_TOKEN", "API_INITIALIZE", "API_IS_LOGGED_IN", "API_LAUNCH_EMAIL_VERIFICATION", "API_LAUNCH_IDENTITYFLOW", "API_LAUNCH_LOGIN", "API_LAUNCH_NEWSLETTERS", "API_LAUNCH_PROFILE", "API_LAUNCH_REAUTH", "API_LOGOUT", "API_SET_DEFAULT_OPTIONS", "API_SET_INLINE_NEWSLETTERS", "EVENT_EXTERNAL_LINK", "EVENT_LAUNCH_EMAIL_VERIFICATION", "EVENT_LAUNCH_IDENTITYFLOW", "EVENT_LAUNCH_LOGIN", "EVENT_LAUNCH_NEWSLETTERS", "EVENT_LAUNCH_PROFILE", "EVENT_LAUNCH_REAUTH", "LOG_CLEAR_STORAGE", "LOG_GET_CONFIG_DATA", "LOG_INSTALL", "LOG_MIGRATE", "SERVICE_CONSENT_TOKEN", "SERVICE_DOWNLOAD_CONFIG", "SERVICE_LOGOUT", "SERVICE_MIGRATE_TOKEN", "SERVICE_REFRESH_GUEST", "SERVICE_REFRESH_TOKEN", "SERVICE_REGISTER_DEVICE", "SERVICE_UPDATE_GUEST", "SERVICE_UPDATE_MARKETING", "throttleAmount", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum EventAction {
    API_GET_CONSENT_TOKEN("api:get:consenttoken", Throttle.NONE),
    API_GET_GUEST("api:get:guest", Throttle.NONE),
    API_GET_INLINE_NEWSLETTERS("api:get:inlinenewsletters", Throttle.NONE),
    API_GET_SWID("api:get:swid", Throttle.NONE),
    API_GET_TOKEN("api:get:token", Throttle.NONE),
    API_INITIALIZE("api:initialize", Throttle.NONE),
    API_IS_LOGGED_IN("api:isloggedin", Throttle.NONE),
    API_LAUNCH_EMAIL_VERIFICATION("api:launch:emailverification", Throttle.NONE),
    API_LAUNCH_IDENTITYFLOW("api:launch:identityflow", Throttle.NONE),
    API_LAUNCH_LOGIN("api:launch:login", Throttle.NONE),
    API_LAUNCH_NEWSLETTERS("api:launch:newsletters", Throttle.NONE),
    API_LAUNCH_PROFILE("api:launch:profile", Throttle.NONE),
    API_LAUNCH_REAUTH("api:launch:reauth", Throttle.NONE),
    API_LOGOUT("api:logout", Throttle.NONE),
    API_SET_DEFAULT_OPTIONS("api:set:defaultoptions", Throttle.NONE),
    API_SET_INLINE_NEWSLETTERS("api:set:inlinenewsletters", Throttle.NONE),
    EVENT_EXTERNAL_LINK("event:externallink", Throttle.NONE),
    EVENT_LAUNCH_EMAIL_VERIFICATION("event:launch:emailverification", Throttle.NONE),
    EVENT_LAUNCH_IDENTITYFLOW("event:launch:identityflow", Throttle.NONE),
    EVENT_LAUNCH_LOGIN("event:launch:login", Throttle.NONE),
    EVENT_LAUNCH_NEWSLETTERS("event:launch:newsletters", Throttle.NONE),
    EVENT_LAUNCH_PROFILE("event:launch:profile", Throttle.NONE),
    EVENT_LAUNCH_REAUTH("event:launch:reauth", Throttle.NONE),
    LOG_CLEAR_STORAGE("log:clear:storage", Throttle.NONE),
    LOG_GET_CONFIG_DATA("log:get:config:data", Throttle.NONE),
    LOG_INSTALL("log:install", Throttle.NONE),
    LOG_MIGRATE("log:migrate", Throttle.NONE),
    SERVICE_CONSENT_TOKEN("service:consenttoken", Throttle.NONE),
    SERVICE_DOWNLOAD_CONFIG("service:download:config", Throttle.NONE),
    SERVICE_LOGOUT("service:logout", Throttle.NONE),
    SERVICE_MIGRATE_TOKEN("service:migrate:token", Throttle.NONE),
    SERVICE_REFRESH_GUEST("service:refresh:guest", Throttle.NONE),
    SERVICE_REFRESH_TOKEN("service:refresh:token", Throttle.NONE),
    SERVICE_REGISTER_DEVICE("service:registerdevice", Throttle.NONE),
    SERVICE_UPDATE_GUEST("service:update:guest", Throttle.NONE),
    SERVICE_UPDATE_MARKETING("service:update:marketing", Throttle.NONE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String actionName;
    private final Throttle throttle;

    public static EnumEntries<EventAction> getEntries() {
        return $ENTRIES;
    }

    EventAction(String str, Throttle throttle) {
        this.actionName = str;
        this.throttle = throttle;
    }

    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: throttleAmount, reason: from getter */
    public final Throttle getThrottle() {
        return this.throttle;
    }
}
