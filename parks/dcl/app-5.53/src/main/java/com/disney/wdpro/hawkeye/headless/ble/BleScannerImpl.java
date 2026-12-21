package com.disney.wdpro.hawkeye.headless.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogger;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: BleScanner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BleScannerImpl;", "Lcom/disney/wdpro/hawkeye/headless/ble/BleScanner;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "permissionsAndFeaturesChecker", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "(Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;)V", "advertisements", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "getAdvertisements", "()Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "bondedDevices", "", "Landroid/bluetooth/BluetoothDevice;", "getBondedDevices", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"MissingPermission"})
public final class BleScannerImpl implements BleScanner {
    private final HawkeyeBleLogger bleLogger;
    private final BluetoothAdapter bluetoothAdapter;
    private final HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker;

    public BleScannerImpl(HawkeyeBleLogger bleLogger, HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker) {
        Intrinsics.checkNotNullParameter(bleLogger, "bleLogger");
        Intrinsics.checkNotNullParameter(permissionsAndFeaturesChecker, "permissionsAndFeaturesChecker");
        this.bleLogger = bleLogger;
        this.permissionsAndFeaturesChecker = permissionsAndFeaturesChecker;
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BleScanner
    public HawkeyeResult<Flow<Advertisement>> getAdvertisements() throws NoWhenBranchMatchedException {
        HawkeyeResult<Unit> hawkeyeResultCheckPermissionsAndFeaturesEnabled = this.permissionsAndFeaturesChecker.checkPermissionsAndFeaturesEnabled();
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Success) {
            return new HawkeyeResult.Success(FlowKt.callbackFlow(new BleScannerImpl$advertisements$1(this, null)));
        }
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Failure) {
            return hawkeyeResultCheckPermissionsAndFeaturesEnabled;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BleScanner
    public HawkeyeResult<Set<BluetoothDevice>> getBondedDevices() throws NoWhenBranchMatchedException {
        try {
            HawkeyeResult<Unit> hawkeyeResultCheckPermissionsAndFeaturesEnabled = this.permissionsAndFeaturesChecker.checkPermissionsAndFeaturesEnabled();
            if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Success) {
                BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
                if (bluetoothAdapter == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
                if (bondedDevices != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : bondedDevices) {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                        if (bluetoothDevice.getName() == null) {
                            this.bleLogger.log(new HawkeyeBleLogEvent.UnknownBleFailureEvent(new IllegalStateException("Bluetooth device with no name detected.Device OS Version: " + Build.VERSION.SDK_INT + ' ')));
                        }
                        if (bluetoothDevice.getName() != null) {
                            arrayList.add(obj);
                        }
                    }
                    Set set = CollectionsKt.toSet(arrayList);
                    if (set != null) {
                        return new HawkeyeResult.Success(set);
                    }
                }
                throw new NullPointerException("An error happened while getting bonded devices");
            }
            if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Failure) {
                return hawkeyeResultCheckPermissionsAndFeaturesEnabled;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new HawkeyeResult.Failure(e);
        }
    }
}
