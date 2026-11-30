package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueActionHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0012J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "", "context", "Landroid/content/Context;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "locationSettings", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/PermissionsUtil;Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;)V", "callActionUrl", "", "actionUrl", "", "launcher", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "isDeniedPermanently", "deniedPermanently", "", "isGranted", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class FtueActionHelper {
    public static final String BLUETOOTH_REGEX = "bluetooth";
    public static final String CAMERA_REGEX = "camera";
    public static final String LOCATION_REGEX = "location";
    public static final String MICROPHONE_REGEX = "microphone";
    public static final String NOTIFICATIONS_REGEX = "notifications";
    public static final String PHOTOS_REGEX = "photos";
    private final BluetoothSettingsHelper bluetoothSettingsHelper;
    private final Context context;
    private final LocationSettingsHelper locationSettings;
    private final NotificationsSettingsHelper notificationsSettingsHelper;
    private final PermissionsUtil permissionsUtil;

    public FtueActionHelper(Context context, PermissionsUtil permissionsUtil, LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettings");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        this.context = context;
        this.permissionsUtil = permissionsUtil;
        this.locationSettings = locationSettingsHelper;
        this.bluetoothSettingsHelper = bluetoothSettingsHelper;
        this.notificationsSettingsHelper = notificationsSettingsHelper;
    }

    private void deniedPermanently(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static /* synthetic */ boolean callActionUrl$default(FtueActionHelper ftueActionHelper, String str, ResultLauncher resultLauncher, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callActionUrl");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return ftueActionHelper.callActionUrl(str, resultLauncher, z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean callActionUrl(String actionUrl, ResultLauncher launcher, boolean isDeniedPermanently) {
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        if (isDeniedPermanently) {
            deniedPermanently(launcher.asContext());
            return true;
        }
        switch (actionUrl.hashCode()) {
            case -1367751899:
                if (!actionUrl.equals(CAMERA_REGEX)) {
                    return false;
                }
                this.permissionsUtil.checkOrRequestPermission(launcher, Permissions.CAMERA);
                return true;
            case -989034367:
                if (!actionUrl.equals(PHOTOS_REGEX)) {
                    return false;
                }
                if (Build.VERSION.SDK_INT < 33) {
                    this.permissionsUtil.checkOrRequestPermission(launcher, Permissions.STORAGE);
                }
                return true;
            case 1272354024:
                if (!actionUrl.equals(NOTIFICATIONS_REGEX)) {
                    return false;
                }
                this.notificationsSettingsHelper.runNextAction(launcher);
                return true;
            case 1370921258:
                if (!actionUrl.equals(MICROPHONE_REGEX)) {
                    return false;
                }
                this.permissionsUtil.checkOrRequestPermission(launcher, Permissions.MICROPHONE);
                return true;
            case 1901043637:
                if (!actionUrl.equals(LOCATION_REGEX)) {
                    return false;
                }
                this.locationSettings.runNextAction(launcher);
                return true;
            case 1968882350:
                if (!actionUrl.equals(BLUETOOTH_REGEX)) {
                    return false;
                }
                this.bluetoothSettingsHelper.runNextAction(launcher);
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean isGranted(String actionUrl) {
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        switch (actionUrl.hashCode()) {
            case -1367751899:
                if (actionUrl.equals(CAMERA_REGEX)) {
                    return this.permissionsUtil.isPermissionGranted(this.context, Permissions.CAMERA);
                }
                return false;
            case -989034367:
                if (actionUrl.equals(PHOTOS_REGEX)) {
                    return Build.VERSION.SDK_INT >= 33 || this.permissionsUtil.isPermissionGranted(this.context, Permissions.STORAGE);
                }
                return false;
            case 1272354024:
                return actionUrl.equals(NOTIFICATIONS_REGEX) && this.notificationsSettingsHelper.nextAction() == null;
            case 1370921258:
                if (actionUrl.equals(MICROPHONE_REGEX)) {
                    return this.permissionsUtil.isPermissionGranted(this.context, Permissions.MICROPHONE);
                }
                return false;
            case 1901043637:
                if (actionUrl.equals(LOCATION_REGEX)) {
                    return this.locationSettings.hasServiceAndPermission(this.context);
                }
                return false;
            case 1968882350:
                return actionUrl.equals(BLUETOOTH_REGEX) && this.bluetoothSettingsHelper.nextAction() == null;
            default:
                return false;
        }
    }
}
