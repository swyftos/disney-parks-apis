package com.disney.wdpro.support.permission;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.permission.checker.PermissionChecker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PermissionUtils {
    public static String FIRST_DISPLAY_LOCATION_TIP_DIALOG = "firstDisplayLocationDialog";
    public static String FIRST_DISPLAY_PERMISSION = "firstDisplayPermission";
    public static String FIRST_DISPLAY_TIP_DIALOG = "firstDisplayTipDialog";
    public static String FIRST_LAUNCH_PAYMENT = "firstLaunchPayment";
    public static String HAS_DISPLAY_ALBUM_TIP_DIALOG = "hasDisplayAlbumTipDialog";
    public static String HAS_DISPLAY_CAMERA_TIP_DIALOG = "hasDisplayCameraTipDialog";

    public static boolean cameraGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.CAMERA);
    }

    public static boolean imageGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.READ_MEDIA_IMAGES);
    }

    public static boolean isDisplayTipDialogFirstTime(Context context) {
        return SharedPreferenceUtility.getBoolean(context, FIRST_DISPLAY_TIP_DIALOG, true);
    }

    public static boolean locationGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, "android.permission.ACCESS_FINE_LOCATION", Permission.ACCESS_COARSE_LOCATION);
    }

    public static boolean networkGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.NETWORK);
    }

    public static boolean pushGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.POST_NOTIFICATIONS);
    }

    public static boolean readPhoneStateGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.READ_PHONE_STATE);
    }

    public static void setDisplayTipDialogFirstTime(Context context) {
        SharedPreferenceUtility.putBoolean(context, FIRST_DISPLAY_TIP_DIALOG, false);
    }

    public static boolean storageGranted(Context context, PermissionChecker permissionChecker) {
        return permissionChecker.hasPermission(context, Permission.Group.STORAGE);
    }
}
