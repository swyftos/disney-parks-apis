package com.disney.wdpro.support.permissions;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.dlog.DLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 !2\u00020\u0001:\u0001!B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/permissions/Permissions;", "permissions", "", "isPermissionGranted", "(Landroid/content/Context;Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "target", "checkOrRequestPermission", "(Lcom/disney/wdpro/commons/permissions/ResultLauncher;Lcom/disney/wdpro/commons/permissions/Permissions;)Z", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "launcher", "Lkotlin/Function0;", "", "onSuccess", "checkOrEnableLocationService", "(Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;Lkotlin/jvm/functions/Function0;)V", "isLocationServiceEnabled", "(Landroid/content/Context;)Z", "notifyHasLocation", "isBluetoothServiceEnabled", "()Z", "Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "enableBluetooth", "(Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;)V", "Landroidx/lifecycle/MutableLiveData;", "hasLocation", "Landroidx/lifecycle/MutableLiveData;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class PermissionsUtil {
    private final MutableLiveData<Boolean> hasLocation = new MutableLiveData<>();

    @Inject
    public PermissionsUtil() {
    }

    public boolean isPermissionGranted(Context context, Permissions permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return PermissionsHelper.isPermissionGranted(context, permissions);
    }

    public boolean checkOrRequestPermission(ResultLauncher target, Permissions permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return PermissionsManagerKt.checkOrRequestPermission(target, permissions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void checkOrEnableLocationService$default(PermissionsUtil permissionsUtil, LocationServiceLauncher locationServiceLauncher, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkOrEnableLocationService");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        permissionsUtil.checkOrEnableLocationService(locationServiceLauncher, function0);
    }

    public void checkOrEnableLocationService(LocationServiceLauncher launcher, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        new LocationServiceChecker().checkHighAccuracy(launcher, onSuccess);
    }

    public boolean isLocationServiceEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    public void notifyHasLocation() {
        this.hasLocation.setValue(Boolean.TRUE);
    }

    @SuppressLint({"MissingPermission"})
    public boolean isBluetoothServiceEnabled() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        DLog.w("Device does not support Bluetooth!", new Object[0]);
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public void enableBluetooth(BluetoothServiceLauncher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        launcher.getBluetoothServiceLauncher().launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }
}
