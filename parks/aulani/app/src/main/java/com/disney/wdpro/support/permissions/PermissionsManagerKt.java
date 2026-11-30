package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0002\u0010\u0007\u001a=\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0010\u001a=\u0010\b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0013\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006\u001a'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0018\u001aE\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\"\u001aE\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010#\u001a2\u0010$\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020)2\b\b\u0003\u0010*\u001a\u00020\f\u001a%\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0002\u0010.\u001a\u001a\u0010/\u001a\u00020\u001d2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010-¨\u00060"}, d2 = {"checkIfPermissionsAreGranted", "", "context", "Landroid/content/Context;", "permissions", "", "Lcom/disney/wdpro/commons/permissions/Permissions;", "(Landroid/content/Context;[Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "checkOrRequestPermission", "activity", "Landroid/app/Activity;", "requestCode", "", "permissionsListener", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "permissionsRequested", "(Landroid/app/Activity;ILcom/disney/wdpro/support/permissions/PermissionsListener;[Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "fragment", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;ILcom/disney/wdpro/support/permissions/PermissionsListener;[Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "target", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "permission", "getPermissionsByVersion", "([Lcom/disney/wdpro/commons/permissions/Permissions;)[Lcom/disney/wdpro/commons/permissions/Permissions;", "onRequestPermissionsResult", "", "", "grantedResults", "", "permissionsDialogs", "Lcom/disney/wdpro/support/permissions/PermissionsDialogs;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Landroid/app/Activity;[Ljava/lang/String;[ILcom/disney/wdpro/support/permissions/PermissionsDialogs;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/permissions/PermissionsListener;)V", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;[ILcom/disney/wdpro/support/permissions/PermissionsDialogs;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/support/permissions/PermissionsListener;)V", "showPermissionDialog", "permissionsDialogConfig", "Lcom/disney/wdpro/support/permissions/PermissionDialogConfig;", "positiveButtonText", "permissionsDialogActions", "Lcom/disney/wdpro/support/permissions/PermissionsDialogActions;", "negativeButtonText", "toGrantPermissions", "isGranted", "", "(Ljava/util/Map;)[Ljava/lang/String;", "toGrantResults", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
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

    public static /* synthetic */ boolean checkOrRequestPermission$default(Activity activity, int i, PermissionsListener permissionsListener, Permissions[] permissionsArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            permissionsListener = null;
        }
        return checkOrRequestPermission(activity, i, permissionsListener, permissionsArr);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link checkOrRequestPermission} instead")
    public static final boolean checkOrRequestPermission(Activity activity, int i, PermissionsListener permissionsListener, Permissions... permissionsArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissionsRequested");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        if (checkIfPermissionsAreGranted(applicationContext, permissionsArr)) {
            for (Permissions permissions : permissionsArr) {
                if (permissionsListener != null) {
                    permissionsListener.granted(permissions);
                }
            }
            return true;
        }
        Permissions[] permissionsByVersion = getPermissionsByVersion((Permissions[]) Arrays.copyOf(permissionsArr, permissionsArr.length));
        PermissionsHelper.requestPermission(activity, i, (Permissions[]) Arrays.copyOf(permissionsByVersion, permissionsByVersion.length));
        return false;
    }

    public static /* synthetic */ boolean checkOrRequestPermission$default(Fragment fragment, int i, PermissionsListener permissionsListener, Permissions[] permissionsArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            permissionsListener = null;
        }
        return checkOrRequestPermission(fragment, i, permissionsListener, permissionsArr);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link checkOrRequestPermission} instead")
    public static final boolean checkOrRequestPermission(Fragment fragment, int i, PermissionsListener permissionsListener, Permissions... permissionsArr) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissionsArr, "permissionsRequested");
        Context context = fragment.getContext();
        if (context != null) {
            if (checkIfPermissionsAreGranted(context, permissionsArr)) {
                for (Permissions permissions : permissionsArr) {
                    if (permissionsListener != null) {
                        permissionsListener.granted(permissions);
                    }
                }
                return true;
            }
            Permissions[] permissionsByVersion = getPermissionsByVersion((Permissions[]) Arrays.copyOf(permissionsArr, permissionsArr.length));
            PermissionsHelper.requestPermission(fragment, i, (Permissions[]) Arrays.copyOf(permissionsByVersion, permissionsByVersion.length));
        }
        return false;
    }

    public static final String[] toGrantPermissions(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        int size = map.entrySet().size();
        String[] strArr = new String[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = "";
        }
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            strArr[i] = it.next().getKey();
            arrayList.add(Unit.INSTANCE);
            i++;
        }
        return strArr;
    }

    public static final int[] toGrantResults(Map<String, Boolean> map) {
        int i;
        Intrinsics.checkNotNullParameter(map, "isGranted");
        int[] iArr = new int[map.entrySet().size()];
        Iterator<T> it = map.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                i = i2 + 1;
                iArr[i2] = 0;
            } else {
                i = i2 + 1;
                iArr[i2] = -1;
            }
            i2 = i;
        }
        return iArr;
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Fragment fragment, String[] strArr, int[] iArr, PermissionsDialogs permissionsDialogs, AnalyticsHelper analyticsHelper, PermissionsListener permissionsListener, int i, Object obj) {
        if ((i & 32) != 0) {
            permissionsListener = null;
        }
        onRequestPermissionsResult(fragment, strArr, iArr, permissionsDialogs, analyticsHelper, permissionsListener);
    }

    public static final void onRequestPermissionsResult(Fragment fragment, String[] strArr, int[] iArr, PermissionsDialogs permissionsDialogs, AnalyticsHelper analyticsHelper, PermissionsListener permissionsListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(permissionsDialogs, "permissionsDialogs");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        PermissionsHelper.onRequestPermissionsResult(fragment, strArr, iArr, analyticsHelper, new ProcessPermissionActions(permissionsListener, fragment.getContext(), permissionsDialogs));
    }

    public static /* synthetic */ void onRequestPermissionsResult$default(Activity activity, String[] strArr, int[] iArr, PermissionsDialogs permissionsDialogs, AnalyticsHelper analyticsHelper, PermissionsListener permissionsListener, int i, Object obj) {
        if ((i & 32) != 0) {
            permissionsListener = null;
        }
        onRequestPermissionsResult(activity, strArr, iArr, permissionsDialogs, analyticsHelper, permissionsListener);
    }

    public static final void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr, PermissionsDialogs permissionsDialogs, AnalyticsHelper analyticsHelper, PermissionsListener permissionsListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(permissionsDialogs, "permissionsDialogs");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        PermissionsHelper.onRequestPermissionsResult(activity, strArr, iArr, analyticsHelper, new ProcessPermissionActions(permissionsListener, activity, permissionsDialogs));
    }

    public static /* synthetic */ void showPermissionDialog$default(Context context, PermissionDialogConfig permissionDialogConfig, int i, PermissionsDialogActions permissionsDialogActions, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = -1;
        }
        showPermissionDialog(context, permissionDialogConfig, i, permissionsDialogActions, i2);
    }

    public static final void showPermissionDialog(Context context, PermissionDialogConfig permissionDialogConfig, int i, final PermissionsDialogActions permissionsDialogActions, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionsDialogConfig");
        Intrinsics.checkNotNullParameter(permissionsDialogActions, "permissionsDialogActions");
        DisneyAlertDialog.Builder builder = new DisneyAlertDialog.Builder(context, R.style.PermissionDeniedDialogStyle);
        builder.setCanceledOnTouchOutside(false).setMessage(permissionDialogConfig.getMessage()).setPositiveButton(context.getString(i), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permissions.PermissionsManagerKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                PermissionsManagerKt.showPermissionDialog$lambda$2(permissionsDialogActions, dialogInterface, i3);
            }
        });
        String title = permissionDialogConfig.getTitle();
        if (title != null) {
            builder.setTitle(title);
        }
        if (i2 != -1) {
            builder.setNegativeButton(context.getString(i2), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permissions.PermissionsManagerKt$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    PermissionsManagerKt.showPermissionDialog$lambda$4(permissionsDialogActions, dialogInterface, i3);
                }
            });
        }
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionDialog$lambda$2(PermissionsDialogActions permissionsDialogActions, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(permissionsDialogActions, "$permissionsDialogActions");
        permissionsDialogActions.positiveAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionDialog$lambda$4(PermissionsDialogActions permissionsDialogActions, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(permissionsDialogActions, "$permissionsDialogActions");
        permissionsDialogActions.negativeAction();
    }

    private static final boolean checkIfPermissionsAreGranted(Context context, Permissions[] permissionsArr) {
        for (Permissions permissions : permissionsArr) {
            if (!PermissionsHelper.isPermissionGranted(context, permissions)) {
                return false;
            }
        }
        return true;
    }

    private static final Permissions[] getPermissionsByVersion(Permissions... permissionsArr) {
        List mutableList = ArraysKt.toMutableList(permissionsArr);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            if (((Permissions) it.next()) == Permissions.LOCATION && !mutableList.contains(Permissions.LOCATION_COURSE)) {
                mutableList.add(Permissions.LOCATION_COURSE);
            }
        }
        Object[] array = mutableList.toArray(new Permissions[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (Permissions[]) array;
    }
}
