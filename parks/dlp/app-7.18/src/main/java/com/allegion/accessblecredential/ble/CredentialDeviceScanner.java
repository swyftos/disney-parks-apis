package com.allegion.accessblecredential.ble;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.core.enums.AlBLEDeviceType;
import com.allegion.core.enums.ProtocolBlockType;
import com.allegion.core.enums.SapphireStatus;
import com.allegion.core.exception.BleException;
import com.allegion.core.operations.support.HexConverter;
import com.allegion.core.scanning.Advertisement;
import com.allegion.core.scanning.BleScanner;
import com.allegion.logging.AlLog;
import com.amazonaws.services.s3.internal.Constants;
import java.util.EnumSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/allegion/accessblecredential/ble/CredentialDeviceScanner;", "Lcom/allegion/core/scanning/BleScanner;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "(Landroid/content/Context;)V", "ADVERT_VERSION_2", "", "bleScannerDevicesListener", "Lcom/allegion/accessblecredential/ble/CredentialDeviceScanner$BleScannerDevicesListener;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getProtocolVersion", "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "ad", "Lcom/allegion/core/scanning/Advertisement;", "isSapphireDevice", "", "advert", "onLeScan", "", BuildConfig.DEVICE_KEY_REFERENCE, "Landroid/bluetooth/BluetoothDevice;", "rssi", "scanRecord", "", "platinumDeviceFound", "setBleScannerDevicesListener", "scannerDevicesListener", "BleScannerDevicesListener", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CredentialDeviceScanner extends BleScanner {
    private final int ADVERT_VERSION_2;

    @Nullable
    private BleScannerDevicesListener bleScannerDevicesListener;

    @NotNull
    private final ReentrantLock lock;

    @FunctionalInterface
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/allegion/accessblecredential/ble/CredentialDeviceScanner$BleScannerDevicesListener;", "", "onAllegionDeviceFound", "", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "exception", "Lcom/allegion/core/exception/BleException;", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface BleScannerDevicesListener {
        void onAllegionDeviceFound(@NotNull CredentialBLEDevice device, @Nullable BleException exception);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialDeviceScanner(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.ADVERT_VERSION_2 = 2;
        this.lock = new ReentrantLock();
    }

    private final AlProtocolVersion getProtocolVersion(Advertisement ad) {
        ProtocolBlockType protocolBlockType = ProtocolBlockType.SAPPHIRE;
        return ad.getSecurityVersion(protocolBlockType) <= AlProtocolVersion.values().length ? AlProtocolVersion.values()[ad.getSecurityVersion(protocolBlockType) - 1] : AlProtocolVersion.PLATINUM_V1;
    }

    private final boolean isSapphireDevice(Advertisement advert) {
        return advert.isAllegion() && advert.getVersion() == this.ADVERT_VERSION_2 && advert.isProtocolBlockPresent(ProtocolBlockType.SAPPHIRE);
    }

    private final void platinumDeviceFound(BluetoothDevice device, Advertisement ad, int rssi) {
        if (this.bleScannerDevicesListener == null) {
            return;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(ProtocolBlockType.class);
        for (ProtocolBlockType protocolBlockType : ProtocolBlockType.values()) {
            if (ad.getSecurityVersion(protocolBlockType) != -1) {
                ProtocolBlockType protocolBlockType2 = ProtocolBlockType.SAPPHIRE;
                if (!ad.isCommissioned(protocolBlockType2) && !ad.isFDR(protocolBlockType2)) {
                    enumSetNoneOf.add(protocolBlockType);
                }
            }
        }
        boolean z = ad.getSapphireStatus(ProtocolBlockType.SAPPHIRE) == SapphireStatus.NEAR_CONNECTIONS;
        byte[] serialNumber = ad.getSerialNumber();
        Intrinsics.checkNotNullExpressionValue(serialNumber, "getSerialNumber(...)");
        AlBLEDeviceType deviceType = ad.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        Intrinsics.checkNotNull(enumSetNoneOf);
        final CredentialBLEDevice credentialBLEDevice = new CredentialBLEDevice(device, serialNumber, deviceType, rssi, enumSetNoneOf, getProtocolVersion(ad), z);
        BleScanner.scannerHandler.post(new Runnable() { // from class: com.allegion.accessblecredential.ble.CredentialDeviceScanner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialDeviceScanner.platinumDeviceFound$lambda$0(this.f$0, credentialBLEDevice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void platinumDeviceFound$lambda$0(CredentialDeviceScanner credentialDeviceScanner, CredentialBLEDevice credentialBLEDevice) {
        Intrinsics.checkNotNullParameter(credentialDeviceScanner, "this$0");
        Intrinsics.checkNotNullParameter(credentialBLEDevice, "$credentialDevice");
        credentialDeviceScanner.lock.lock();
        try {
            BleScannerDevicesListener bleScannerDevicesListener = credentialDeviceScanner.bleScannerDevicesListener;
            if (bleScannerDevicesListener != null) {
                bleScannerDevicesListener.onAllegionDeviceFound(credentialBLEDevice, null);
            }
        } finally {
            credentialDeviceScanner.lock.unlock();
        }
    }

    @Override // com.allegion.core.scanning.BleScanner
    public void onLeScan(@NotNull BluetoothDevice device, int rssi, @NotNull byte[] scanRecord, @NotNull Advertisement advert) {
        Intrinsics.checkNotNullParameter(device, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(scanRecord, "scanRecord");
        Intrinsics.checkNotNullParameter(advert, "advert");
        String strBytesToString = HexConverter.bytesToString(scanRecord);
        Intrinsics.checkNotNullExpressionValue(strBytesToString, "bytesToString(...)");
        AlLog.i(strBytesToString, new Object[0]);
        String name = device.getName();
        if (name == null) {
            name = Constants.NULL_VERSION_ID;
        }
        AlLog.i(name, ": ", Integer.valueOf(rssi), "power");
        if (isSapphireDevice(advert)) {
            platinumDeviceFound(device, advert, rssi);
        }
    }

    public final void setBleScannerDevicesListener(@Nullable BleScannerDevicesListener scannerDevicesListener) {
        this.lock.lock();
        if (scannerDevicesListener != null) {
            try {
                this.bleScannerDevicesListener = scannerDevicesListener;
            } finally {
                this.lock.unlock();
            }
        }
    }
}
