package com.disney.flutter.permissions.dse_flutter_permissions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PermissionStatus.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/flutter/permissions/dse_flutter_permissions/PermissionStatus;", "", "eventName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Granted", "Denied", "Enabled", "Disabled", "Unknown", "NotSupported", "AskPermission", "GoSettings", "getEventName", "dse_flutter_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum PermissionStatus {
    Granted("granted"),
    Denied("denied"),
    Enabled("enabled"),
    Disabled("disabled"),
    Unknown(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN),
    NotSupported("not_supported"),
    AskPermission("ask_permission"),
    GoSettings("go_setting");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String eventName;

    public static EnumEntries<PermissionStatus> getEntries() {
        return $ENTRIES;
    }

    PermissionStatus(String str) {
        this.eventName = str;
    }

    public final String getEventName() {
        return this.eventName;
    }
}
