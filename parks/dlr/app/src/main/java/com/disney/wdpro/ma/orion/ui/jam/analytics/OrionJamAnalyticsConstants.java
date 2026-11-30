package com.disney.wdpro.ma.orion.ui.jam.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/analytics/OrionJamAnalyticsConstants;", "", "<init>", "()V", "KEY_GUESTS_WITH_ERRORS", "", "KEY_ELIGIBILITY", "KEY_USER_ALERT", "KEY_ALERT_MESSAGE", "KEY_ALERT_TITLE", "KEY_CONFLICT_MESSAGE", "ACTION_NSF_CONTINUE", "ACTION_NSF_REMOVE_GUEST", "VALUE_PAGE_NAME", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionJamAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_NSF_CONTINUE = "NSF_Continue";

    @NotNull
    public static final String ACTION_NSF_REMOVE_GUEST = "NSF_RemoveGuest";

    @NotNull
    public static final OrionJamAnalyticsConstants INSTANCE = new OrionJamAnalyticsConstants();

    @NotNull
    public static final String KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String KEY_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

    @NotNull
    public static final String KEY_ELIGIBILITY = "vq.eligibility";

    @NotNull
    public static final String KEY_GUESTS_WITH_ERRORS = "fastpass.errors";

    @NotNull
    public static final String KEY_USER_ALERT = "user.alert";

    @NotNull
    public static final String VALUE_PAGE_NAME = "commerce/experience/expeditedaccess/book/nsf";

    private OrionJamAnalyticsConstants() {
    }
}
