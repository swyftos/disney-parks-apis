package com.disney.wdpro.commons.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.google.common.collect.Maps;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f\u001a=\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001f\u001a=\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010 \u001aM\u0010!\u001a\u00020\u00172\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\"\u001a1\u0010#\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\t\"\u00020\u000fH\u0007¢\u0006\u0002\u0010&\u001a1\u0010#\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\t\"\u00020\u000fH\u0007¢\u0006\u0002\u0010'\u001a'\u0010#\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\t\"\u00020\u000f¢\u0006\u0002\u0010(\u001a\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002\u001a\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"BLUETOOTH_SET", "", "", "LOCATION_SET", "grantPermissions", "", "target", "", "permissions", "", "(Ljava/lang/Object;[Ljava/lang/String;)Z", "isPermissionDenied", "activity", "Landroid/app/Activity;", "permission", "Lcom/disney/wdpro/commons/permissions/Permissions;", "fragment", "Landroidx/fragment/app/Fragment;", "isPermissionDeniedPermanently", "isPermissionGranted", "context", "Landroid/content/Context;", "onRequestPermissionsResult", "", "processedPermissions", "grantedResults", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "permissionActions", "Lcom/disney/wdpro/commons/permissions/PermissionActions;", "(Landroid/app/Activity;[Ljava/lang/String;[ILcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/commons/permissions/PermissionActions;)V", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;[ILcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/commons/permissions/PermissionActions;)V", "processPermissionRequest", "([Ljava/lang/String;[ILcom/disney/wdpro/commons/permissions/PermissionActions;Lcom/disney/wdpro/analytics/AnalyticsHelper;Landroidx/fragment/app/Fragment;Landroid/app/Activity;)V", "requestPermission", "requestCode", "", "(Landroid/app/Activity;I[Lcom/disney/wdpro/commons/permissions/Permissions;)V", "(Landroidx/fragment/app/Fragment;I[Lcom/disney/wdpro/commons/permissions/Permissions;)V", "(Ljava/lang/Object;[Lcom/disney/wdpro/commons/permissions/Permissions;)V", "shouldShowRationale", "android-ref-commons_release"}, k = 2, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class PermissionsHelper {
    private static final Set<String> LOCATION_SET = SetsKt.setOf(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"});
    private static final Set<String> BLUETOOTH_SET = SetsKt.setOf(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"});

    private static final boolean grantPermissions(Object obj, String[] strArr) throws UnsupportedOperationException {
        if (!(obj instanceof ResultLauncher)) {
            return false;
        }
        String str = (String) ArraysKt.first(strArr);
        if (LOCATION_SET.contains(str)) {
            LocationPermissionLauncher locationPermissionLauncher = obj instanceof LocationPermissionLauncher ? (LocationPermissionLauncher) obj : null;
            if (locationPermissionLauncher == null) {
                return false;
            }
            locationPermissionLauncher.getLocationPermissionLauncher().launch(strArr);
            return true;
        }
        if (BLUETOOTH_SET.contains(str)) {
            BluetoothPermissionLauncher bluetoothPermissionLauncher = obj instanceof BluetoothPermissionLauncher ? (BluetoothPermissionLauncher) obj : null;
            if (bluetoothPermissionLauncher == null) {
                return false;
            }
            bluetoothPermissionLauncher.getBluetoothPermissionLauncher().launch(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            PermissionLauncher permissionLauncher = obj instanceof PermissionLauncher ? (PermissionLauncher) obj : null;
            if (permissionLauncher == null) {
                return false;
            }
            permissionLauncher.getPermissionLauncher().launch(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            PermissionLauncher permissionLauncher2 = obj instanceof PermissionLauncher ? (PermissionLauncher) obj : null;
            if (permissionLauncher2 == null) {
                return false;
            }
            permissionLauncher2.getPermissionLauncher().launch(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
            PermissionLauncher permissionLauncher3 = obj instanceof PermissionLauncher ? (PermissionLauncher) obj : null;
            if (permissionLauncher3 == null) {
                return false;
            }
            permissionLauncher3.getPermissionLauncher().launch(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.POST_NOTIFICATIONS")) {
            NotificationsPermissionLauncher notificationsPermissionLauncher = obj instanceof NotificationsPermissionLauncher ? (NotificationsPermissionLauncher) obj : null;
            if (notificationsPermissionLauncher == null) {
                return false;
            }
            notificationsPermissionLauncher.getNotificationsPermissionLauncher().launch(str);
            return true;
        }
        throw new UnsupportedOperationException("Permission not handled: " + str);
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Activity activity, String[] strArr, int[] iArr, AnalyticsHelper analyticsHelper, PermissionActions permissionActions, int i, Object obj) {
        if ((i & 16) != 0) {
            permissionActions = null;
        }
        onRequestPermissionsResult(activity, strArr, iArr, analyticsHelper, permissionActions);
    }

    public static final void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr, AnalyticsHelper analyticsHelper, PermissionActions permissionActions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(strArr, "processedPermissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        processPermissionRequest$default(strArr, iArr, permissionActions, analyticsHelper, null, activity, 16, null);
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Fragment fragment, String[] strArr, int[] iArr, AnalyticsHelper analyticsHelper, PermissionActions permissionActions, int i, Object obj) {
        if ((i & 16) != 0) {
            permissionActions = null;
        }
        onRequestPermissionsResult(fragment, strArr, iArr, analyticsHelper, permissionActions);
    }

    public static final void onRequestPermissionsResult(Fragment fragment, String[] strArr, int[] iArr, AnalyticsHelper analyticsHelper, PermissionActions permissionActions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        processPermissionRequest$default(strArr, iArr, permissionActions, analyticsHelper, fragment, null, 32, null);
    }

    public static final boolean isPermissionGranted(Context context, Permissions permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        return ContextCompat.checkSelfPermission(context, permissions.getPermissionName()) == 0;
    }

    public static final boolean isPermissionDeniedPermanently(Activity activity, Permissions permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        return (isPermissionGranted(activity, permissions) || shouldShowRationale(activity, permissions.getPermissionName())) ? false : true;
    }

    public static final boolean isPermissionDeniedPermanently(Fragment fragment, Permissions permissions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context);
        return (isPermissionGranted(context, permissions) || shouldShowRationale(fragment, permissions.getPermissionName())) ? false : true;
    }

    public static final boolean isPermissionDenied(Activity activity, Permissions permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        return !isPermissionGranted(activity, permissions) && shouldShowRationale(activity, permissions.getPermissionName());
    }

    public static final boolean isPermissionDenied(Fragment fragment, Permissions permissions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context);
        return !isPermissionGranted(context, permissions) && shouldShowRationale(fragment, permissions.getPermissionName());
    }

    static /* synthetic */ void processPermissionRequest$default(String[] strArr, int[] iArr, PermissionActions permissionActions, AnalyticsHelper analyticsHelper, Fragment fragment, Activity activity, int i, Object obj) {
        if ((i & 16) != 0) {
            fragment = null;
        }
        if ((i & 32) != 0) {
            activity = null;
        }
        processPermissionRequest(strArr, iArr, permissionActions, analyticsHelper, fragment, activity);
    }

    private static final void processPermissionRequest(String[] strArr, int[] iArr, PermissionActions permissionActions, AnalyticsHelper analyticsHelper, Fragment fragment, Activity activity) {
        boolean zShouldShowRationale;
        String str;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            Permissions permissionByName = Permissions.INSTANCE.getPermissionByName(strArr[i]);
            if (permissionByName != null) {
                if (fragment != null) {
                    zShouldShowRationale = shouldShowRationale(fragment, permissionByName.getPermissionName());
                } else {
                    Intrinsics.checkNotNull(activity);
                    zShouldShowRationale = shouldShowRationale(activity, permissionByName.getPermissionName());
                }
                int i2 = iArr[i];
                if (i2 == -1 && !zShouldShowRationale) {
                    if (permissionActions != null) {
                        permissionActions.deniedPermanently(permissionByName);
                    }
                    str = PermissionsAnalyticsKt.PERMISSION_DENIED_PERMANENTLY_ACTION;
                } else if (i2 == -1 && zShouldShowRationale) {
                    if (permissionActions != null) {
                        permissionActions.denied(permissionByName);
                    }
                    str = PermissionsAnalyticsKt.PERMISSION_DENIED_ACTION;
                } else if (i2 == 0) {
                    if (permissionActions != null) {
                        permissionActions.granted(permissionByName);
                    }
                    str = PermissionsAnalyticsKt.PERMISSION_ALLOW_ACTION;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(permissionByName.getAnalyticsName(), PermissionsAnalyticsKt.BACKGROUND_LOCATION_PERMISSION_ANALYTICS) && !Intrinsics.areEqual(permissionByName.getAnalyticsName(), "Location") && !Intrinsics.areEqual(permissionByName.getAnalyticsName(), PermissionsAnalyticsKt.BLUETOOTH_ENABLE_ANALYTICS) && !Intrinsics.areEqual(permissionByName.getAnalyticsName(), PermissionsAnalyticsKt.NOTIFICATIONS_ANALYTICS) && str != null) {
                    analyticsHelper.trackAction(str, Maps.immutableEntry(PermissionsAnalyticsKt.LINK_CATEGORY, PermissionsAnalyticsKt.GLOBAL), Maps.immutableEntry(PermissionsAnalyticsKt.PERMISSION_TYPE, permissionByName.getAnalyticsName()));
                }
            }
        }
    }

    private static final boolean shouldShowRationale(Activity activity, String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    private static final boolean shouldShowRationale(Fragment fragment, String str) {
        return fragment.shouldShowRequestPermissionRationale(str);
    }

    public static final void requestPermission(Object obj, Permissions... permissionsArr) throws UnsupportedOperationException {
        Intrinsics.checkNotNullParameter(obj, "target");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissions");
        ArrayList arrayList = new ArrayList(permissionsArr.length);
        for (Permissions permissions : permissionsArr) {
            arrayList.add(permissions.getPermissionName());
        }
        Object[] array = arrayList.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (!grantPermissions(obj, strArr)) {
            throw new UnsupportedOperationException("target does not implement correct ResultLauncher implementation. TARGET: " + obj.getClass().getCanonicalName() + " for PERMISSION:" + strArr[0]);
        }
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void requestPermission(Activity activity, int i, Permissions... permissionsArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissions");
        ArrayList arrayList = new ArrayList(permissionsArr.length);
        for (Permissions permissions : permissionsArr) {
            arrayList.add(permissions.getPermissionName());
        }
        Object[] array = arrayList.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (grantPermissions(activity, strArr)) {
            return;
        }
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void requestPermission(Fragment fragment, int i, Permissions... permissionsArr) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissions");
        ArrayList arrayList = new ArrayList(permissionsArr.length);
        for (Permissions permissions : permissionsArr) {
            arrayList.add(permissions.getPermissionName());
        }
        Object[] array = arrayList.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (grantPermissions(fragment, strArr)) {
            return;
        }
        fragment.requestPermissions(strArr, i);
    }
}
