package com.allegion.accessblecredential.controllers;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accessblecredential.ble.CredentialBLEDevice;
import com.allegion.accessblecredential.ble.CredentialDeviceScanner;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.core.exception.BleException;
import com.allegion.core.scanning.BleScanner;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001&B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u001c\u0010\u0019\u001a\u00020\u001a2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001b\u001a\u00020\u000eJ\u001a\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\u0014\u0010\"\u001a\u00020\u00182\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\nJ\u0006\u0010%\u001a\u00020\u0018R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/allegion/accessblecredential/controllers/AlBLEController;", "Lcom/allegion/core/scanning/BleScanner$BleScanListener;", "Lcom/allegion/accessblecredential/ble/CredentialDeviceScanner$BleScannerDevicesListener;", "()V", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "listener", "Lcom/allegion/accessblecredential/controllers/AlBLEController$IBleControllerListener;", "(Landroid/content/Context;Lcom/allegion/accessblecredential/controllers/AlBLEController$IBleControllerListener;)V", "SCAN_TIME_IN_SECONDS", "", "bleControllerListener", "list", "Ljava/util/ArrayList;", "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "bleDevices", "getBleDevices", "()Ljava/util/ArrayList;", "setBleDevices", "(Ljava/util/ArrayList;)V", "credentialBleDevices", "mBleScanner", "Lcom/allegion/accessblecredential/ble/CredentialDeviceScanner;", "clearBleDevices", "", "deviceIsStored", "", BuildConfig.DEVICE_KEY_REFERENCE, "onAllegionDeviceFound", "exception", "Lcom/allegion/core/exception/BleException;", "onStartScan", "except", "onStopScan", "resetRssiValues", "startScanner", "scanTime", "stopScanner", "IBleControllerListener", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlBLEController implements BleScanner.BleScanListener, CredentialDeviceScanner.BleScannerDevicesListener {
    private final int SCAN_TIME_IN_SECONDS;

    @Nullable
    private IBleControllerListener bleControllerListener;

    @Nullable
    private ArrayList<CredentialBLEDevice> credentialBleDevices;

    @Nullable
    private CredentialDeviceScanner mBleScanner;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/allegion/accessblecredential/controllers/AlBLEController$IBleControllerListener;", "", "onError", "", "except", "Lcom/allegion/core/exception/BleException;", "onNewDeviceFound", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "onScanningStateChanged", "isScanning", "", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IBleControllerListener {
        void onError(@NotNull BleException except);

        void onNewDeviceFound(@NotNull CredentialBLEDevice device);

        void onScanningStateChanged(boolean isScanning);
    }

    public AlBLEController() {
        this.SCAN_TIME_IN_SECONDS = 3;
        this.credentialBleDevices = new ArrayList<>();
    }

    public final void clearBleDevices() {
        ArrayList<CredentialBLEDevice> arrayList = this.credentialBleDevices;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            arrayList.clear();
        }
    }

    public final boolean deviceIsStored(@NotNull ArrayList<CredentialBLEDevice> list, @NotNull CredentialBLEDevice device) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(device, BuildConfig.DEVICE_KEY_REFERENCE);
        if (!list.contains(device)) {
            return false;
        }
        list.get(list.indexOf(device)).setRssiSearchValue(device.getRssiSearchValue());
        return true;
    }

    @Nullable
    public final ArrayList<CredentialBLEDevice> getBleDevices() {
        return this.credentialBleDevices;
    }

    @Override // com.allegion.accessblecredential.ble.CredentialDeviceScanner.BleScannerDevicesListener
    public void onAllegionDeviceFound(@NotNull CredentialBLEDevice device, @Nullable BleException exception) {
        Intrinsics.checkNotNullParameter(device, BuildConfig.DEVICE_KEY_REFERENCE);
        if (exception != null) {
            AlLog.i("Exception - %s", exception.toString());
            return;
        }
        ArrayList<CredentialBLEDevice> bleDevices = getBleDevices();
        Intrinsics.checkNotNull(bleDevices);
        bleDevices.add(device);
        IBleControllerListener iBleControllerListener = this.bleControllerListener;
        if (iBleControllerListener != null) {
            iBleControllerListener.onNewDeviceFound(device);
        }
    }

    @Override // com.allegion.core.scanning.BleScanner.BleScanListener
    public void onStartScan(@Nullable BleException except) {
        if (except != null) {
            stopScanner();
            IBleControllerListener iBleControllerListener = this.bleControllerListener;
            if (iBleControllerListener != null) {
                iBleControllerListener.onError(except);
            }
            AlLog.i("Exception - %s", except.toString());
        }
        IBleControllerListener iBleControllerListener2 = this.bleControllerListener;
        if (iBleControllerListener2 != null) {
            iBleControllerListener2.onScanningStateChanged(true);
        }
        AlLog.i("Scan Started", new Object[0]);
    }

    @Override // com.allegion.core.scanning.BleScanner.BleScanListener
    public void onStopScan() {
        AlLog.i("Scan Stopped", new Object[0]);
        IBleControllerListener iBleControllerListener = this.bleControllerListener;
        if (iBleControllerListener != null) {
            iBleControllerListener.onScanningStateChanged(false);
        }
    }

    public final void resetRssiValues(@NotNull ArrayList<CredentialBLEDevice> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<CredentialBLEDevice> it = list.iterator();
        while (it.hasNext()) {
            it.next().setRssiSearchValue(0);
        }
    }

    public final void setBleDevices(@Nullable ArrayList<CredentialBLEDevice> arrayList) {
        ArrayList<CredentialBLEDevice> arrayList2 = this.credentialBleDevices;
        Intrinsics.checkNotNull(arrayList2);
        Intrinsics.checkNotNull(arrayList);
        arrayList2.addAll(arrayList);
    }

    public final void startScanner() {
        CredentialDeviceScanner credentialDeviceScanner = this.mBleScanner;
        Intrinsics.checkNotNull(credentialDeviceScanner);
        credentialDeviceScanner.startScan(this.SCAN_TIME_IN_SECONDS);
    }

    public final void stopScanner() {
        CredentialDeviceScanner credentialDeviceScanner = this.mBleScanner;
        Intrinsics.checkNotNull(credentialDeviceScanner);
        credentialDeviceScanner.stopScan();
    }

    public final void startScanner(int scanTime) {
        clearBleDevices();
        CredentialDeviceScanner credentialDeviceScanner = this.mBleScanner;
        Intrinsics.checkNotNull(credentialDeviceScanner);
        credentialDeviceScanner.startScan(scanTime);
    }

    public AlBLEController(@NotNull Context context, @NotNull IBleControllerListener iBleControllerListener) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(iBleControllerListener, "listener");
        this.SCAN_TIME_IN_SECONDS = 3;
        CredentialDeviceScanner credentialDeviceScanner = new CredentialDeviceScanner(context);
        this.mBleScanner = credentialDeviceScanner;
        Intrinsics.checkNotNull(credentialDeviceScanner);
        credentialDeviceScanner.setOnBleScanListener(this);
        CredentialDeviceScanner credentialDeviceScanner2 = this.mBleScanner;
        Intrinsics.checkNotNull(credentialDeviceScanner2);
        credentialDeviceScanner2.setBleScannerDevicesListener(this);
        this.bleControllerListener = iBleControllerListener;
        this.credentialBleDevices = new ArrayList<>();
    }
}
