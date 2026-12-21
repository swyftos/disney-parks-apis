package com.disney.wdpro.commons.permissions;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"", "target", "", "", "permissions", "", "grantPermissions", "(Ljava/lang/Object;[Ljava/lang/String;)Z", "Lcom/disney/wdpro/commons/permissions/Permissions;", "", "requestPermission", "(Ljava/lang/Object;[Lcom/disney/wdpro/commons/permissions/Permissions;)V", "Landroid/content/Context;", "context", "permission", "isPermissionGranted", "(Landroid/content/Context;Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "", "LOCATION_SET", "Ljava/util/Set;", "BLUETOOTH_SET", "android-ref-commons_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@JvmName(name = "PermissionsHelper")
@SourceDebugExtension({"SMAP\nPermissionsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,335:1\n11335#2:336\n11670#2,3:337\n11335#2:342\n11670#2,3:343\n11335#2:348\n11670#2,3:349\n37#3,2:340\n37#3,2:346\n37#3,2:352\n*S KotlinDebug\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n*L\n127#1:336\n127#1:337,3\n141#1:342\n141#1:343,3\n156#1:348\n156#1:349,3\n127#1:340,2\n141#1:346,2\n156#1:352,2\n*E\n"})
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

    public static final boolean isPermissionGranted(Context context, Permissions permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        return ContextCompat.checkSelfPermission(context, permissions.getPermissionName()) == 0;
    }

    public static final void requestPermission(Object obj, Permissions... permissionsArr) throws UnsupportedOperationException {
        Intrinsics.checkNotNullParameter(obj, "target");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissions");
        ArrayList arrayList = new ArrayList(permissionsArr.length);
        for (Permissions permissions : permissionsArr) {
            arrayList.add(permissions.getPermissionName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (grantPermissions(obj, strArr)) {
            return;
        }
        throw new UnsupportedOperationException("target does not implement correct ResultLauncher implementation. TARGET: " + obj.getClass().getCanonicalName() + " for PERMISSION:" + strArr[0]);
    }
}
