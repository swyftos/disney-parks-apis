package com.allegion.accessblecredential.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accessblecredential.R;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.core.exception.BleException;
import com.allegion.core.operations.BlePeripheral;
import com.allegion.core.operations.gatt.GattLookup;
import com.allegion.logging.AlLog;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u001a\b\u0016\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020'H\u0014J\n\u0010+\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0014J\u0018\u0010/\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\u0006\u00100\u001a\u00020\rH\u0014J\u0018\u00101\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\u0006\u00100\u001a\u00020\rH\u0014J\u0018\u00102\u001a\u00020'2\u0006\u00103\u001a\u0002042\u0006\u00100\u001a\u00020\rH\u0014J\u0010\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\rH\u0014J\u0010\u00107\u001a\u00020'2\u0006\u00100\u001a\u00020\rH\u0014J\u0012\u00108\u001a\u00020'2\b\u00109\u001a\u0004\u0018\u00010\u001dH\u0016J#\u0010:\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110<H\u0010¢\u0006\u0002\b=J\u0015\u0010>\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b?R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006@"}, d2 = {"Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "Lcom/allegion/core/operations/BlePeripheral;", BuildConfig.DEVICE_KEY_REFERENCE, "Landroid/bluetooth/BluetoothDevice;", "serialNumber", "", "protocolVersion", "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;Lcom/allegion/accessblecredential/enums/AlProtocolVersion;Landroid/content/Context;)V", "BLE_CREDENTIAL_DATA", "TIME_OUT_DELAY", "", "characteristicName", "dataPackets", "", "", "gattLookup", "Lcom/allegion/core/operations/gatt/GattLookup;", "mtuSize", "getMtuSize", "()I", "setMtuSize", "(I)V", "noOpListener", "com/allegion/accessblecredential/ble/CredentialBLEPeripheral$noOpListener$1", "Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral$noOpListener$1;", "peripheralTransportListener", "Lcom/allegion/accessblecredential/listeners/IAlBlePeripheralTransportListener;", "getProtocolVersion", "()Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "setProtocolVersion", "(Lcom/allegion/accessblecredential/enums/AlProtocolVersion;)V", "getSerialNumber", "()Ljava/lang/String;", "setSerialNumber", "(Ljava/lang/String;)V", "connectFailed", "", "e", "Lcom/allegion/core/exception/BleException;", "disconnected", "getGattLookup", "onCharacteristicChanged", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "onCharacteristicRead", "status", "onCharacteristicWrite", "onDescriptorWrite", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onMtuChanged", "mtu", "onServicesDiscovered", "setPeripheralTransportListener", "listener", "writeCharacteristic", "data", "", "writeCharacteristic$AccessBleCredential_release", "writeNotificationDescriptorToLock", "writeNotificationDescriptorToLock$AccessBleCredential_release", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class CredentialBLEPeripheral extends BlePeripheral {

    @NotNull
    private final String BLE_CREDENTIAL_DATA;
    private final int TIME_OUT_DELAY;

    @NotNull
    private String characteristicName;

    @Nullable
    private Iterator<byte[]> dataPackets;

    @Nullable
    private GattLookup gattLookup;
    private int mtuSize;

    @NotNull
    private final CredentialBLEPeripheral$noOpListener$1 noOpListener;

    @Nullable
    private IAlBlePeripheralTransportListener peripheralTransportListener;

    @NotNull
    private AlProtocolVersion protocolVersion;

    @NotNull
    private String serialNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.allegion.accessblecredential.ble.CredentialBLEPeripheral$noOpListener$1, com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener] */
    public CredentialBLEPeripheral(@NotNull BluetoothDevice bluetoothDevice, @NotNull String str, @NotNull AlProtocolVersion alProtocolVersion, @NotNull Context context) throws AlBleComponentException {
        super(bluetoothDevice, context, false);
        Intrinsics.checkNotNullParameter(bluetoothDevice, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(str, "serialNumber");
        Intrinsics.checkNotNullParameter(alProtocolVersion, "protocolVersion");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.serialNumber = str;
        this.protocolVersion = alProtocolVersion;
        this.BLE_CREDENTIAL_DATA = "BleCredentialData";
        this.TIME_OUT_DELAY = 100000;
        this.characteristicName = "BleCredentialData";
        this.mtuSize = 247;
        ?? r2 = new IAlBlePeripheralTransportListener() { // from class: com.allegion.accessblecredential.ble.CredentialBLEPeripheral$noOpListener$1
            @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
            public void onConnection() {
            }

            @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
            public void onConnectionFailed() {
            }

            @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
            public void onDataReceived(@NotNull byte[] data) throws AlBleComponentException {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
            public void onDisconnection() {
            }

            @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
            public void onException(@NotNull Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }
        };
        this.noOpListener = r2;
        this.peripheralTransportListener = r2;
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.credential_gatt_profile);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            this.gattLookup = GattLookup.getInstance(inputStreamOpenRawResource);
        } catch (Exception e) {
            AlLog.e(e, "The gatt profile was not loaded.", new Object[0]);
            throw new AlBleComponentException("The gatt profile was not loaded.", e);
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void connectFailed(@NotNull BleException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        AlLog.d("Connection failed", new Object[0]);
        try {
            setBleState(BlePeripheral.BleState.INITIAL);
            disconnect(false);
        } catch (Exception e2) {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
            iAlBlePeripheralTransportListener.onException(e2);
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void disconnected() {
        IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
        Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
        iAlBlePeripheralTransportListener.onDisconnection();
        setBleState(BlePeripheral.BleState.INITIAL);
        AlLog.d("Disconnected connection to lock", new Object[0]);
    }

    @Override // com.allegion.core.operations.BlePeripheral
    @Nullable
    protected GattLookup getGattLookup() {
        return this.gattLookup;
    }

    public int getMtuSize() {
        return this.mtuSize;
    }

    @NotNull
    public final AlProtocolVersion getProtocolVersion() {
        return this.protocolVersion;
    }

    @NotNull
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onCharacteristicChanged(@NotNull BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        try {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
            byte[] value = characteristic.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iAlBlePeripheralTransportListener.onDataReceived(value);
        } catch (AlBleComponentException e) {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener2 = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener2);
            iAlBlePeripheralTransportListener2.onException(e);
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onCharacteristicRead(@NotNull BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        AlLog.d("Characteristic read: ", characteristic.getValue());
        try {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
            byte[] value = characteristic.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iAlBlePeripheralTransportListener.onDataReceived(value);
        } catch (AlBleComponentException e) {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener2 = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener2);
            iAlBlePeripheralTransportListener2.onException(e);
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onCharacteristicWrite(@NotNull BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        Iterator<byte[]> it = this.dataPackets;
        Intrinsics.checkNotNull(it);
        if (it.hasNext()) {
            Iterator<byte[]> it2 = this.dataPackets;
            Intrinsics.checkNotNull(it2);
            byte[] next = it2.next();
            if (writeCharacteristic(this.characteristicName, next, 1)) {
                AlLog.d("Write Characteristic: ", Hex.toHexString(next));
                AlLog.d("Successful write", new Object[0]);
            }
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onDescriptorWrite(@NotNull BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
            byte[] value = descriptor.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iAlBlePeripheralTransportListener.onDataReceived(value);
        } catch (AlBleComponentException e) {
            IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener2 = this.peripheralTransportListener;
            Intrinsics.checkNotNull(iAlBlePeripheralTransportListener2);
            iAlBlePeripheralTransportListener2.onException(e);
        }
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onMtuChanged(int mtu) {
        setMtuSize(mtu);
        IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener = this.peripheralTransportListener;
        Intrinsics.checkNotNull(iAlBlePeripheralTransportListener);
        iAlBlePeripheralTransportListener.onConnection();
    }

    @Override // com.allegion.core.operations.BlePeripheral
    protected void onServicesDiscovered(int status) {
        AlLog.d("Services Discovered: ", Integer.valueOf(status));
        if (getGatt() != null) {
            setBleState(BlePeripheral.BleState.GATT_CONNECTED);
            getGatt().requestMtu(getMtuSize());
        }
    }

    public void setMtuSize(int i) {
        this.mtuSize = i;
    }

    public void setPeripheralTransportListener(@Nullable IAlBlePeripheralTransportListener listener) {
        if (listener == null) {
            this.peripheralTransportListener = this.noOpListener;
        } else {
            this.peripheralTransportListener = listener;
        }
    }

    public final void setProtocolVersion(@NotNull AlProtocolVersion alProtocolVersion) {
        Intrinsics.checkNotNullParameter(alProtocolVersion, "<set-?>");
        this.protocolVersion = alProtocolVersion;
    }

    public final void setSerialNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serialNumber = str;
    }

    public void writeCharacteristic$AccessBleCredential_release(@NotNull String characteristic, @NotNull List<byte[]> data) {
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<byte[]> it = data.iterator();
        this.dataPackets = it;
        this.characteristicName = characteristic;
        Intrinsics.checkNotNull(it);
        if (writeCharacteristic(characteristic, it.next(), 1)) {
            AlLog.d("Successful write", new Object[0]);
        } else {
            this.dataPackets = data.iterator();
        }
    }

    public final void writeNotificationDescriptorToLock$AccessBleCredential_release(@NotNull String characteristicName) {
        IAlBlePeripheralTransportListener iAlBlePeripheralTransportListener;
        Intrinsics.checkNotNullParameter(characteristicName, "characteristicName");
        if (writeNotificationDescriptor(characteristicName, true) || (iAlBlePeripheralTransportListener = this.peripheralTransportListener) == null) {
            return;
        }
        iAlBlePeripheralTransportListener.onConnectionFailed();
    }
}
