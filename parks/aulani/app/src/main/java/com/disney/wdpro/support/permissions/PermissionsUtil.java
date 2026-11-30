package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.Task;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Singleton
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0005H\u0017J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016H\u0016J*\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J*\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020 H\u0017J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%H\u0016J\b\u0010&\u001a\u00020\u0005H\u0017J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010)\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "", "()V", "hasLocation", "Landroidx/lifecycle/MutableLiveData;", "", "checkOrEnableBluetoothService", "fragment", "Landroidx/fragment/app/Fragment;", "requestCode", "", "checkOrEnableLocationService", "", "context", "Landroid/content/Context;", "settingsRequestCode", "response", "Lcom/disney/wdpro/support/permissions/DeviceCheckSuccessfulResponse;", "isAlwaysShow", "launcher", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "onSuccess", "Lkotlin/Function0;", "checkOrRequestPermission", "target", "Landroid/app/Activity;", "permissionsListener", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "permissions", "Lcom/disney/wdpro/commons/permissions/Permissions;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "enableBluetooth", "Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "fetchCheckLocationServiceTask", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "getHasLocation", "Landroidx/lifecycle/LiveData;", "isBluetoothServiceEnabled", "isLocationServiceEnabled", "isPermissionGranted", "notifyHasLocation", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PermissionsUtil {
    public static final String HAS_LOCATION_SUFFIX = ".intent.HAS_LOCATION";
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

    @Deprecated(message = "Not supported after 7.12. Please use checkOrRequestPermission(ResultLauncher, Permissions) instead")
    public boolean checkOrRequestPermission(Activity target, int requestCode, PermissionsListener permissionsListener, Permissions permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return PermissionsManagerKt.checkOrRequestPermission(target, requestCode, permissionsListener, permissions);
    }

    @Deprecated(message = "Not supported after 7.12. Please use checkOrRequestPermission(ResultLauncher, Permissions) instead")
    public boolean checkOrRequestPermission(Fragment target, int requestCode, PermissionsListener permissionsListener, Permissions permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return PermissionsManagerKt.checkOrRequestPermission(target, requestCode, permissionsListener, permissions);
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

    public static /* synthetic */ void checkOrEnableLocationService$default(PermissionsUtil permissionsUtil, Context context, int i, DeviceCheckSuccessfulResponse deviceCheckSuccessfulResponse, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkOrEnableLocationService");
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        permissionsUtil.checkOrEnableLocationService(context, i, deviceCheckSuccessfulResponse, z);
    }

    @Deprecated(message = "Not supported after 7.12. Use checkOrEnableLocationService(ResultLauncher, onSuccess: () -> Unit) instead")
    public void checkOrEnableLocationService(Context context, int settingsRequestCode, DeviceCheckSuccessfulResponse response, boolean isAlwaysShow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        DeviceSettingsCheckerKt.checkHighAccuracy(context, Integer.valueOf(settingsRequestCode), response, isAlwaysShow);
    }

    public Task<LocationSettingsResponse> fetchCheckLocationServiceTask(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LocationServiceChecker().checkHighAccuracy(context);
    }

    public boolean isLocationServiceEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(FtueActionHelper.LOCATION_REGEX);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    public LiveData<Boolean> getHasLocation() {
        return this.hasLocation;
    }

    public void notifyHasLocation() {
        this.hasLocation.setValue(true);
    }

    public boolean isBluetoothServiceEnabled() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        DLog.w("Device does not support Bluetooth!", new Object[0]);
        return false;
    }

    public void enableBluetooth(BluetoothServiceLauncher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        launcher.getBluetoothServiceLauncher().launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }

    public boolean checkOrEnableBluetoothService(Fragment fragment, int requestCode) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (isBluetoothServiceEnabled()) {
            return true;
        }
        enableBluetooth((BluetoothServiceLauncher) fragment);
        return false;
    }
}
