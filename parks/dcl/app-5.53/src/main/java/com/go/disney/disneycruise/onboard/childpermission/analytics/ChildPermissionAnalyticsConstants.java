package com.go.disney.disneycruise.onboard.childpermission.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.common.collect.Maps;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionAnalyticsConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010'\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00188\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalyticsConstants;", "", "<init>", "()V", "LINK_CATEGORY", "", "ENTITY_TYPE", "CHILD_PERMISSIONS", "CHILD_PERMISSIONS_CONNECTION_ERROR", "CHILD_PERMISSIONS_SERVICE_ERROR", "CHILD_PRIVACY_DISCLOSURE_LOAD_ERROR", "CHILD_PRIVACY_DISCLOSURE_CONNECTION_ERROR", "CHILD_PRIVACY_DISCLOSURE_SERVICE_ERROR", "TOGGLE_ON_ALL", "TOGGLE_ON", "TOGGLE_OFF_ALL", "PROFILE", "MINOR_ACCOUNT_NOT_ENABLED", "MINOR_LOCATE_PERMISSION_SETTINGS", "CHILD_PERMISSIONS_HALFSTACK", "MINOR_TRY_AGAIN", "CHILD_PERMISSION_HALFSTACK_CLOSE", "SET_APP_PERMISSION", "ACCOUNT_LINK_CATEGORY_CONTEXT", "", "getACCOUNT_LINK_CATEGORY_CONTEXT", "()Ljava/util/Map$Entry;", "CHILD_PERMISSION_CONTEXT", "getCHILD_PERMISSION_CONTEXT", "SET_APP_PERMISSION_STATE_CONTEXT", "getSET_APP_PERMISSION_STATE_CONTEXT", "SET_APP_PERMISSION_CONTEXT", "getSET_APP_PERMISSION_CONTEXT", "SET_APP_PERMISSION_TRACK_STATE_CONTEXT", "getSET_APP_PERMISSION_TRACK_STATE_CONTEXT", "MY_ACCOUNT_CONTEXT", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionAnalyticsConstants {
    private static final Map.Entry<String, String> ACCOUNT_LINK_CATEGORY_CONTEXT;
    public static final String CHILD_PERMISSIONS = "ChildPermissions";
    public static final String CHILD_PERMISSIONS_CONNECTION_ERROR = "ChildPermissionsConnectionError";
    public static final String CHILD_PERMISSIONS_HALFSTACK = "ChildPermissionsHalfstack";
    public static final String CHILD_PERMISSIONS_SERVICE_ERROR = "ChildPermissionsServiceError";
    private static final Map.Entry<String, String> CHILD_PERMISSION_CONTEXT;
    public static final String CHILD_PERMISSION_HALFSTACK_CLOSE = "ChildPermissionsHalfstack_Close";
    public static final String CHILD_PRIVACY_DISCLOSURE_CONNECTION_ERROR = "ChildPrivacyDisclosureConnectionError";
    public static final String CHILD_PRIVACY_DISCLOSURE_LOAD_ERROR = "ChildPrivacyDisclosureLoadError";
    public static final String CHILD_PRIVACY_DISCLOSURE_SERVICE_ERROR = "ChildPrivacyDisclosureServiceError";
    public static final String ENTITY_TYPE = "entity.type";
    public static final ChildPermissionAnalyticsConstants INSTANCE = new ChildPermissionAnalyticsConstants();
    private static final String LINK_CATEGORY = "link.category=";
    public static final String MINOR_ACCOUNT_NOT_ENABLED = "Minor_AccountNotEnabled";
    public static final String MINOR_LOCATE_PERMISSION_SETTINGS = "Minor_LocatePermissionSettings";
    public static final String MINOR_TRY_AGAIN = "Minor_TryAgain";

    @JvmField
    public static final Map.Entry<String, String> MY_ACCOUNT_CONTEXT;
    public static final String PROFILE = "Profile";
    public static final String SET_APP_PERMISSION = "SetAppPermissions";
    private static final Map.Entry<String, String> SET_APP_PERMISSION_CONTEXT;
    private static final Map.Entry<String, String> SET_APP_PERMISSION_STATE_CONTEXT;
    private static final Map.Entry<String, String> SET_APP_PERMISSION_TRACK_STATE_CONTEXT;
    public static final String TOGGLE_OFF_ALL = "ToggleOffAll";
    public static final String TOGGLE_ON = "ToggleOn";
    public static final String TOGGLE_ON_ALL = "ToggleOnAll";

    private ChildPermissionAnalyticsConstants() {
    }

    static {
        Map.Entry<String, String> entryImmutableEntry = Maps.immutableEntry("link.category=", "LinkReservation");
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry, "immutableEntry(...)");
        ACCOUNT_LINK_CATEGORY_CONTEXT = entryImmutableEntry;
        Map.Entry<String, String> entryImmutableEntry2 = Maps.immutableEntry("link.category=", CHILD_PERMISSIONS);
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry2, "immutableEntry(...)");
        CHILD_PERMISSION_CONTEXT = entryImmutableEntry2;
        Map.Entry<String, String> entryImmutableEntry3 = Maps.immutableEntry("entity.type", SET_APP_PERMISSION);
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry3, "immutableEntry(...)");
        SET_APP_PERMISSION_STATE_CONTEXT = entryImmutableEntry3;
        Map.Entry<String, String> entryImmutableEntry4 = Maps.immutableEntry("link.category=", SET_APP_PERMISSION);
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry4, "immutableEntry(...)");
        SET_APP_PERMISSION_CONTEXT = entryImmutableEntry4;
        Map.Entry<String, String> entryImmutableEntry5 = Maps.immutableEntry("entity.type", CHILD_PERMISSIONS);
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry5, "immutableEntry(...)");
        SET_APP_PERMISSION_TRACK_STATE_CONTEXT = entryImmutableEntry5;
        Map.Entry<String, String> entryImmutableEntry6 = Maps.immutableEntry("link.category=", "Profile");
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry6, "immutableEntry(...)");
        MY_ACCOUNT_CONTEXT = entryImmutableEntry6;
    }

    public final Map.Entry<String, String> getACCOUNT_LINK_CATEGORY_CONTEXT() {
        return ACCOUNT_LINK_CATEGORY_CONTEXT;
    }

    public final Map.Entry<String, String> getCHILD_PERMISSION_CONTEXT() {
        return CHILD_PERMISSION_CONTEXT;
    }

    public final Map.Entry<String, String> getSET_APP_PERMISSION_STATE_CONTEXT() {
        return SET_APP_PERMISSION_STATE_CONTEXT;
    }

    public final Map.Entry<String, String> getSET_APP_PERMISSION_CONTEXT() {
        return SET_APP_PERMISSION_CONTEXT;
    }

    public final Map.Entry<String, String> getSET_APP_PERMISSION_TRACK_STATE_CONTEXT() {
        return SET_APP_PERMISSION_TRACK_STATE_CONTEXT;
    }
}
