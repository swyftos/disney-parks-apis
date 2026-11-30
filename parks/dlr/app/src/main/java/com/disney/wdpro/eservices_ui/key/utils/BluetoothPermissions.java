package com.disney.wdpro.eservices_ui.key.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;", "", "permissionName", "", "analyticsName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPermissionName", "()Ljava/lang/String;", "getAnalyticsName", "CONNECT", "ADVERTISE", "SCAN", "LOCATION", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum BluetoothPermissions {
    CONNECT("android.permission.BLUETOOTH_CONNECT", BluetoothPermissionsHelper.CONNECT_PERMISSION_ANALYTICS),
    ADVERTISE("android.permission.BLUETOOTH_ADVERTISE", BluetoothPermissionsHelper.ADVERTISE_PERMISSION_ANALYTICS),
    SCAN("android.permission.BLUETOOTH_SCAN", BluetoothPermissionsHelper.SCAN_PERMISSION_ANALYTICS),
    LOCATION("android.permission.ACCESS_FINE_LOCATION", "Location");


    @NotNull
    private final String analyticsName;

    @NotNull
    private final String permissionName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions$Companion;", "", "<init>", "()V", "getPermissionByName", "Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;", "name", "", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final BluetoothPermissions getPermissionByName(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (BluetoothPermissions bluetoothPermissions : BluetoothPermissions.values()) {
                if (Intrinsics.areEqual(bluetoothPermissions.getPermissionName(), name)) {
                    return bluetoothPermissions;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    BluetoothPermissions(String str, String str2) {
        this.permissionName = str;
        this.analyticsName = str2;
    }

    @NotNull
    public static EnumEntries<BluetoothPermissions> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    @NotNull
    public final String getPermissionName() {
        return this.permissionName;
    }
}
