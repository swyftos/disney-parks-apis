package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.api.common.CarrierType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeHeadlessPermissionsAndFeaturesChecker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "applicationContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "requiredPermissionsForAndroidS", "", "", "requiredPermissionsForBelowAndroidS", "checkIfFeaturesEnabled", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "checkPermissionsAndFeaturesEnabled", "checkPermissionsGranted", "", "permissions", "getBluetoothEnabledResult", "getLocationEnabledResult", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl implements HawkeyeHeadlessPermissionsAndFeaturesChecker {
    private final Context applicationContext;
    private final List<String> requiredPermissionsForAndroidS;
    private final List<String> requiredPermissionsForBelowAndroidS;

    public HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.requiredPermissionsForAndroidS = CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"});
        this.requiredPermissionsForBelowAndroidS = CollectionsKt.listOf("android.permission.ACCESS_FINE_LOCATION");
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.HawkeyeHeadlessPermissionsAndFeaturesChecker
    public HawkeyeResult<Unit> checkPermissionsAndFeaturesEnabled() {
        if (!checkPermissionsGranted(Build.VERSION.SDK_INT >= 31 ? this.requiredPermissionsForAndroidS : this.requiredPermissionsForBelowAndroidS)) {
            return new HawkeyeResult.Failure(HawkeyePermissionsException.HawkeyeMissingPermissionsException.INSTANCE);
        }
        return checkIfFeaturesEnabled();
    }

    private final boolean checkPermissionsGranted(List<String> permissions) {
        List<String> list = permissions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (this.applicationContext.checkSelfPermission((String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    private final HawkeyeResult<Unit> checkIfFeaturesEnabled() {
        HawkeyeResult<Unit> bluetoothEnabledResult = getBluetoothEnabledResult();
        HawkeyeResult<Unit> locationEnabledResult = getLocationEnabledResult();
        if (bluetoothEnabledResult instanceof HawkeyeResult.Failure) {
            return bluetoothEnabledResult;
        }
        return locationEnabledResult instanceof HawkeyeResult.Failure ? locationEnabledResult : new HawkeyeResult.Success(Unit.INSTANCE);
    }

    private final HawkeyeResult<Unit> getBluetoothEnabledResult() {
        Object systemService = this.applicationContext.getSystemService(CarrierType.BLUETOOTH);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        Intrinsics.checkNotNullExpressionValue(adapter, "applicationContext.getSy…BluetoothManager).adapter");
        return adapter.isEnabled() ? new HawkeyeResult.Success(Unit.INSTANCE) : new HawkeyeResult.Failure(HawkeyePermissionsException.HawkeyeBluetoothNotEnabledException.INSTANCE);
    }

    private final HawkeyeResult<Unit> getLocationEnabledResult() {
        Object systemService = this.applicationContext.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isLocationEnabled() ? new HawkeyeResult.Success(Unit.INSTANCE) : new HawkeyeResult.Failure(HawkeyePermissionsException.HawkeyeLocationNotEnabledException.INSTANCE);
    }
}
