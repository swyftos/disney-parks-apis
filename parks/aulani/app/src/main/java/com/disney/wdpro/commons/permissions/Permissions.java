package com.disney.wdpro.commons.permissions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/permissions/Permissions;", "", "permissionName", "", "analyticsName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAnalyticsName", "()Ljava/lang/String;", "getPermissionName", "LOCATION_COURSE", "LOCATION", "BACKGROUND_LOCATION", "CAMERA", "STORAGE", "ACCOUNTS", "BLUETOOTH_SCAN", "BLUETOOTH_CONNECT", "BLUETOOTH_ADVERTISE", "MICROPHONE", "NOTIFICATIONS", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum Permissions {
    LOCATION_COURSE("android.permission.ACCESS_COARSE_LOCATION", "Location"),
    LOCATION("android.permission.ACCESS_FINE_LOCATION", "Location"),
    BACKGROUND_LOCATION("android.permission.ACCESS_BACKGROUND_LOCATION", PermissionsAnalyticsKt.BACKGROUND_LOCATION_PERMISSION_ANALYTICS),
    CAMERA("android.permission.CAMERA", PermissionsAnalyticsKt.CAMERA_PERMISSION_ANALYTICS),
    STORAGE("android.permission.WRITE_EXTERNAL_STORAGE", PermissionsAnalyticsKt.STORAGE_PERMISSION_ANALYTICS),
    ACCOUNTS("android.permission.GET_ACCOUNTS", PermissionsAnalyticsKt.ACCOUNTS_PERMISSION_ANALYTICS),
    BLUETOOTH_SCAN("android.permission.BLUETOOTH_SCAN", PermissionsAnalyticsKt.BLUETOOTH_SCAN_ANALYTICS),
    BLUETOOTH_CONNECT("android.permission.BLUETOOTH_CONNECT", PermissionsAnalyticsKt.BLUETOOTH_CONNECT_ANALYTICS),
    BLUETOOTH_ADVERTISE("android.permission.BLUETOOTH_ADVERTISE", PermissionsAnalyticsKt.BLUETOOTH_ADVERTISE_ANALYTICS),
    MICROPHONE("android.permission.RECORD_AUDIO", PermissionsAnalyticsKt.MICROPHONE_PERMISSION_ANALYTICS),
    NOTIFICATIONS("android.permission.POST_NOTIFICATIONS", PermissionsAnalyticsKt.NOTIFICATIONS_ANALYTICS);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String analyticsName;
    private final String permissionName;

    Permissions(String str, String str2) {
        this.permissionName = str;
        this.analyticsName = str2;
    }

    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    public final String getPermissionName() {
        return this.permissionName;
    }

    /* JADX INFO: compiled from: PermissionsHelper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/permissions/Permissions$Companion;", "", "()V", "getPermissionByName", "Lcom/disney/wdpro/commons/permissions/Permissions;", "name", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Permissions getPermissionByName(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (Permissions permissions : Permissions.values()) {
                if (Intrinsics.areEqual(permissions.getPermissionName(), name)) {
                    return permissions;
                }
            }
            return null;
        }
    }
}
