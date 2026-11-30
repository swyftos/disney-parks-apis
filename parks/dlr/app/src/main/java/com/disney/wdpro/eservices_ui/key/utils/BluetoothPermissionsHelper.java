package com.disney.wdpro.eservices_ui.key.utils;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.analytics.k;
import g.c;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a5\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0001\"\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0016\u001a\u001d\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001d\u001a\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001e\u001aM\u0010 \u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b \u0010!\u001a/\u0010\"\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010$\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010$\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010&\"\u0014\u0010'\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010)\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010(\"\u0014\u0010*\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006+"}, d2 = {"Lg/c;", "", "", "activityResultLauncher", "Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;", "permissions", "", "requestPermission", "(Lg/c;[Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;)V", "Landroid/app/Activity;", "activity", "", "", "processedPermissions", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/key/utils/PermissionActions;", "permissionActions", "onRequestPermissionsResult", "(Landroid/app/Activity;Ljava/util/Map;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/key/utils/PermissionActions;)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;Ljava/util/Map;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/key/utils/PermissionActions;)V", "Landroid/content/Context;", "context", "permission", "isPermissionGranted", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;)Z", "isPermissionDeniedPermanently", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;)Z", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;)Z", "isPermissionDenied", "processPermissionRequest", "(Ljava/util/Map;Lcom/disney/wdpro/eservices_ui/key/utils/PermissionActions;Lcom/disney/wdpro/analytics/k;Landroidx/fragment/app/Fragment;Landroid/app/Activity;)V", "checkNotNull", "(Lcom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissions;Landroidx/fragment/app/Fragment;Landroid/app/Activity;)Z", "shouldShowRationale", "(Landroid/app/Activity;Ljava/lang/String;)Z", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Z", "CONNECT_PERMISSION_ANALYTICS", "Ljava/lang/String;", "ADVERTISE_PERMISSION_ANALYTICS", "SCAN_PERMISSION_ANALYTICS", "resort-key_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "BluetoothPermissionsHelper")
@SourceDebugExtension({"SMAP\nBluetoothPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothPermissionHelper.kt\ncom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissionsHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n11561#2:165\n11896#2,3:166\n37#3,2:169\n1869#4,2:171\n*S KotlinDebug\n*F\n+ 1 BluetoothPermissionHelper.kt\ncom/disney/wdpro/eservices_ui/key/utils/BluetoothPermissionsHelper\n*L\n58#1:165\n58#1:166,3\n58#1:169,2\n119#1:171,2\n*E\n"})
public final class BluetoothPermissionsHelper {

    @NotNull
    public static final String ADVERTISE_PERMISSION_ANALYTICS = "Bluetooth Advertise";

    @NotNull
    public static final String CONNECT_PERMISSION_ANALYTICS = "Bluetooth Connect";

    @NotNull
    public static final String SCAN_PERMISSION_ANALYTICS = "Bluetooth Scan";

    private static final boolean checkNotNull(BluetoothPermissions bluetoothPermissions, Fragment fragment, Activity activity) {
        if (fragment != null) {
            return shouldShowRationale(fragment, bluetoothPermissions.getPermissionName());
        }
        if (activity != null) {
            return shouldShowRationale(activity, bluetoothPermissions.getPermissionName());
        }
        return false;
    }

    static /* synthetic */ boolean checkNotNull$default(BluetoothPermissions bluetoothPermissions, Fragment fragment, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            fragment = null;
        }
        if ((i & 4) != 0) {
            activity = null;
        }
        return checkNotNull(bluetoothPermissions, fragment, activity);
    }

    public static final boolean isPermissionDenied(@NotNull Activity activity, @NotNull BluetoothPermissions bluetoothPermissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bluetoothPermissions, "permission");
        return !isPermissionGranted(activity, bluetoothPermissions) && shouldShowRationale(activity, bluetoothPermissions.getPermissionName());
    }

    public static final boolean isPermissionDeniedPermanently(@NotNull Activity activity, @NotNull BluetoothPermissions bluetoothPermissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bluetoothPermissions, "permission");
        return (isPermissionGranted(activity, bluetoothPermissions) || shouldShowRationale(activity, bluetoothPermissions.getPermissionName())) ? false : true;
    }

    public static final boolean isPermissionGranted(@NotNull Context context, @NotNull BluetoothPermissions bluetoothPermissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bluetoothPermissions, "permission");
        return a.checkSelfPermission(context, bluetoothPermissions.getPermissionName()) == 0;
    }

    public static final void onRequestPermissionsResult(@NotNull Activity activity, @NotNull Map<String, Boolean> map, @NotNull k kVar, @Nullable PermissionActions permissionActions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(map, "processedPermissions");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        processPermissionRequest$default(map, permissionActions, kVar, null, activity, 8, null);
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Activity activity, Map map, k kVar, PermissionActions permissionActions, int i, Object obj) {
        if ((i & 8) != 0) {
            permissionActions = null;
        }
        onRequestPermissionsResult(activity, (Map<String, Boolean>) map, kVar, permissionActions);
    }

    private static final void processPermissionRequest(Map<String, Boolean> map, PermissionActions permissionActions, k kVar, Fragment fragment, Activity activity) {
        for (String str : map.keySet()) {
            BluetoothPermissions permissionByName = BluetoothPermissions.INSTANCE.getPermissionByName(str);
            if (permissionByName != null) {
                boolean zCheckNotNull = checkNotNull(permissionByName, fragment, activity);
                Boolean bool = map.get(str);
                Boolean bool2 = Boolean.FALSE;
                if (!Intrinsics.areEqual(bool, bool2) || zCheckNotNull) {
                    if (Intrinsics.areEqual(map.get(str), bool2) && zCheckNotNull) {
                        if (permissionActions != null) {
                            permissionActions.denied(permissionByName);
                        }
                    } else if (permissionActions != null) {
                        permissionActions.granted(permissionByName);
                    }
                } else if (permissionActions != null) {
                    permissionActions.deniedPermanently(permissionByName);
                }
            }
        }
    }

    static /* synthetic */ void processPermissionRequest$default(Map map, PermissionActions permissionActions, k kVar, Fragment fragment, Activity activity, int i, Object obj) {
        if ((i & 8) != 0) {
            fragment = null;
        }
        if ((i & 16) != 0) {
            activity = null;
        }
        processPermissionRequest(map, permissionActions, kVar, fragment, activity);
    }

    public static final void requestPermission(@NotNull c<String[]> cVar, @NotNull BluetoothPermissions... bluetoothPermissionsArr) {
        Intrinsics.checkNotNullParameter(cVar, "activityResultLauncher");
        Intrinsics.checkNotNullParameter(bluetoothPermissionsArr, "permissions");
        ArrayList arrayList = new ArrayList(bluetoothPermissionsArr.length);
        for (BluetoothPermissions bluetoothPermissions : bluetoothPermissionsArr) {
            arrayList.add(bluetoothPermissions.getPermissionName());
        }
        cVar.a((String[]) arrayList.toArray(new String[0]));
    }

    private static final boolean shouldShowRationale(Activity activity, String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    public static final void onRequestPermissionsResult(@NotNull Fragment fragment, @NotNull Map<String, Boolean> map, @NotNull k kVar, @Nullable PermissionActions permissionActions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(map, "permissions");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        processPermissionRequest$default(map, permissionActions, kVar, fragment, null, 16, null);
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Fragment fragment, Map map, k kVar, PermissionActions permissionActions, int i, Object obj) {
        if ((i & 8) != 0) {
            permissionActions = null;
        }
        onRequestPermissionsResult(fragment, (Map<String, Boolean>) map, kVar, permissionActions);
    }

    private static final boolean shouldShowRationale(Fragment fragment, String str) {
        return fragment.shouldShowRequestPermissionRationale(str);
    }

    public static final boolean isPermissionDenied(@NotNull Fragment fragment, @NotNull BluetoothPermissions bluetoothPermissions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bluetoothPermissions, "permission");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return !isPermissionGranted(contextRequireContext, bluetoothPermissions) && shouldShowRationale(fragment, bluetoothPermissions.getPermissionName());
    }

    public static final boolean isPermissionDeniedPermanently(@NotNull Fragment fragment, @NotNull BluetoothPermissions bluetoothPermissions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bluetoothPermissions, "permission");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return (isPermissionGranted(contextRequireContext, bluetoothPermissions) || shouldShowRationale(fragment, bluetoothPermissions.getPermissionName())) ? false : true;
    }
}
