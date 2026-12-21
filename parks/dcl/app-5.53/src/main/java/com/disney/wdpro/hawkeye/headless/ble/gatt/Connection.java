package com.disney.wdpro.hawkeye.headless.ble.gatt;

import android.bluetooth.BluetoothGatt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection;", "", "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Callback;", "callback", "<init>", "(Landroid/bluetooth/BluetoothGatt;Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Callback;)V", "", "close", "()V", "Landroid/bluetooth/BluetoothGatt;", "getBluetoothGatt$hawkeye_headless_ble_release", "()Landroid/bluetooth/BluetoothGatt;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Callback;", "Lkotlinx/coroutines/sync/Mutex;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "GattRequestRejectedException", "GattStatusException", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Connection {
    private final BluetoothGatt bluetoothGatt;
    private final Callback callback;
    private final Mutex lock;

    /* JADX INFO: compiled from: Connection.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$GattRequestRejectedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GattRequestRejectedException extends RuntimeException {
    }

    public Connection(BluetoothGatt bluetoothGatt, Callback callback) {
        Intrinsics.checkNotNullParameter(bluetoothGatt, "bluetoothGatt");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.bluetoothGatt = bluetoothGatt;
        this.callback = callback;
        this.lock = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: getBluetoothGatt$hawkeye_headless_ble_release, reason: from getter */
    public final BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public final void close() {
        try {
            this.bluetoothGatt.close();
        } catch (SecurityException unused) {
        }
    }

    /* JADX INFO: compiled from: Connection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$GattStatusException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "(Ljava/lang/String;)V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GattStatusException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GattStatusException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
