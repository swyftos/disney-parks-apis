package com.disney.wdpro.support.permissions;

import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007\"\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "target", "Lcom/disney/wdpro/commons/permissions/Permissions;", "permission", "", "checkOrRequestPermission", "(Lcom/disney/wdpro/commons/permissions/ResultLauncher;Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "", "permissionsRequested", "getPermissionsByVersion", "([Lcom/disney/wdpro/commons/permissions/Permissions;)[Lcom/disney/wdpro/commons/permissions/Permissions;", "disney-support-lib_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPermissionsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsManager.kt\ncom/disney/wdpro/support/permissions/PermissionsManagerKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,318:1\n125#2:319\n152#2,3:320\n1855#3,2:323\n37#4,2:325\n*S KotlinDebug\n*F\n+ 1 PermissionsManager.kt\ncom/disney/wdpro/support/permissions/PermissionsManagerKt\n*L\n92#1:319\n92#1:320,3\n106#1:323,2\n231#1:325,2\n*E\n"})
public final class PermissionsManagerKt {
    public static final boolean checkOrRequestPermission(ResultLauncher resultLauncher, Permissions permissions) {
        Intrinsics.checkNotNullParameter(resultLauncher, "target");
        Intrinsics.checkNotNullParameter(permissions, "permission");
        if (PermissionsHelper.isPermissionGranted(resultLauncher.asContext(), permissions)) {
            return true;
        }
        Permissions[] permissionsByVersion = getPermissionsByVersion(permissions);
        PermissionsHelper.requestPermission(resultLauncher, (Permissions[]) Arrays.copyOf(permissionsByVersion, permissionsByVersion.length));
        return false;
    }

    private static final Permissions[] getPermissionsByVersion(Permissions... permissionsArr) {
        List mutableList = ArraysKt.toMutableList(permissionsArr);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            if (((Permissions) it.next()) == Permissions.LOCATION && Build.VERSION.SDK_INT > 30) {
                Permissions permissions = Permissions.LOCATION_COURSE;
                if (!mutableList.contains(permissions)) {
                    mutableList.add(permissions);
                }
            }
        }
        return (Permissions[]) mutableList.toArray(new Permissions[0]);
    }
}
