package com.disney.flutter.permissions.dse_flutter_permissions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.deeplink.DeepLinkFinder;
import com.disney.wdpro.commons.permissions.PermissionsAnalyticsKt;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B'\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0006R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0015"}, d2 = {"Lcom/disney/flutter/permissions/dse_flutter_permissions/Permission;", "", "permissions", "", "", "permissionCode", "", "permissionName", "<init>", "(Ljava/lang/String;I[Ljava/lang/String;ILjava/lang/String;)V", "[Ljava/lang/String;", "Location", PermissionsAnalyticsKt.NOTIFICATIONS_ANALYTICS, PermissionsAnalyticsKt.CAMERA_PERMISSION_ANALYTICS, "Bluetooth", "BluetoothApi31", "Nfc", "getPermissionsArray", "()[Ljava/lang/String;", "getPermissionCode", "Companion", "dse_flutter_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum Permission {
    Location(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 0, DeepLinkFinder.LOCATION_PARAMETER),
    Notifications(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1, "notifications"),
    Camera(new String[]{"android.permission.CAMERA"}, 2, "camera"),
    Bluetooth(new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN"}, 3, "bluetooth"),
    BluetoothApi31(new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}, 3, "bluetooth_api_31"),
    Nfc(new String[0], 4, "nfc");

    private final int permissionCode;
    private final String permissionName;
    private final String[] permissions;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<Permission> getEntries() {
        return $ENTRIES;
    }

    Permission(String[] strArr, int i, String str) {
        this.permissions = strArr;
        this.permissionCode = i;
        this.permissionName = str;
    }

    /* JADX INFO: renamed from: getPermissionsArray, reason: from getter */
    public final String[] getPermissions() {
        return this.permissions;
    }

    public final int getPermissionCode() {
        return this.permissionCode;
    }

    /* JADX INFO: compiled from: Permission.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b¨\u0006\r"}, d2 = {"Lcom/disney/flutter/permissions/dse_flutter_permissions/Permission$Companion;", "", "<init>", "()V", "getPermissionCode", "", "permissionArray", "", "", "([Ljava/lang/String;)I", "getPermissionFromString", "Lcom/disney/flutter/permissions/dse_flutter_permissions/Permission;", "permissionName", "dse_flutter_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getPermissionCode(String[] permissionArray) {
            Intrinsics.checkNotNullParameter(permissionArray, "permissionArray");
            for (Permission permission : Permission.values()) {
                for (String str : permission.permissions) {
                    if (ArraysKt.contains(permissionArray, str)) {
                    }
                }
                return permission.permissionCode;
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        public final Permission getPermissionFromString(String permissionName) {
            Intrinsics.checkNotNullParameter(permissionName, "permissionName");
            for (Permission permission : Permission.values()) {
                if (Intrinsics.areEqual(permission.permissionName, permissionName)) {
                    return permission;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }
}
