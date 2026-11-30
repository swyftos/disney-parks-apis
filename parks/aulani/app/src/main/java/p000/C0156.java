package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰαΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J@\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J(\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J@\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerCallbackBase;", "Landroid/bluetooth/BluetoothGattServerCallback;", "()V", "logger", "Lorg/slf4j/Logger;", "onCharacteristicReadRequest", "", "device", "Landroid/bluetooth/BluetoothDevice;", "requestId", "", "offset", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "onCharacteristicWriteRequest", "preparedWrite", "", "responseNeeded", "value", "", "onConnectionStateChange", "status", "newState", "onDescriptorReadRequest", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onDescriptorWriteRequest", "onExecuteWrite", "execute", "onNotificationSent", "onServiceAdded", "service", "Landroid/bluetooth/BluetoothGattService;", "ble_release"}, k = 1, mv = {1, 1, 16})
public class C0156 extends BluetoothGattServerCallback {

    /* JADX INFO: renamed from: ммм043C043C043Cм, reason: contains not printable characters */
    private final Logger f567043C043C043C;

    public C0156() {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0156.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f567043C043C043C = logger;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicReadRequest(BluetoothDevice device, int requestId, int offset, BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F(".0B614", (char) (C0420.m1522046D046D() ^ 831682916), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(characteristic, C0441.m1559040F040F040F("'-'9),>0>6AC94", (char) (C0419.m1520046D046D046D() ^ 402053435), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        new Object[]{device, Integer.valueOf(requestId), Integer.valueOf(offset), characteristic};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicWriteRequest(BluetoothDevice device, int requestId, BluetoothGattCharacteristic characteristic, boolean preparedWrite, boolean responseNeeded, int offset, byte[] value) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("99I;45", (char) (C0419.m1520046D046D046D() ^ 402053616), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        Intrinsics.checkParameterIsNotNull(characteristic, C0441.m1559040F040F040F("17-?+.<.8079+&", (char) (C0421.m1523046D046D046D046D() ^ (-2116079724)), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        Intrinsics.checkParameterIsNotNull(value, C0441.m1559040F040F040F("\rv\u0001\tw", (char) (C0418.m1516046D046D046D() ^ 1672317463), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        new Object[]{device, Integer.valueOf(requestId), characteristic, Boolean.valueOf(preparedWrite), Boolean.valueOf(responseNeeded), Integer.valueOf(offset), HexUtils.toHex(value)};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onConnectionStateChange(BluetoothDevice device, int status, int newState) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("xx\tzst", (char) (C0420.m1522046D046D() ^ 831682953), (char) (C0419.m1520046D046D046D() ^ 402053573), (char) (C0420.m1522046D046D() ^ 831682817)));
        new Object[]{device.getAddress(), GattErrors.connectionStateToString(newState), GattErrors.gattConnectionStatusToMessage(status)};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorReadRequest(BluetoothDevice device, int requestId, int offset, BluetoothGattDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("HsqTS9", (char) (C0421.m1523046D046D046D046D() ^ (-2116079704)), (char) (C0419.m1520046D046D046D() ^ 402053502), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        Intrinsics.checkParameterIsNotNull(descriptor, C0441.m1557040F040F040F040F("\u0014\u0016%\u0016&\u001e&+'+", (char) (C0418.m1516046D046D046D() ^ 1672317533), (char) (C0418.m1516046D046D046D() ^ 1672317454), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        new Object[]{device, Integer.valueOf(requestId), Integer.valueOf(offset), descriptor};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorWriteRequest(BluetoothDevice device, int requestId, BluetoothGattDescriptor descriptor, boolean preparedWrite, boolean responseNeeded, int offset, byte[] value) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("');/*-", (char) (C0421.m1523046D046D046D046D() ^ (-2116079644)), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(descriptor, C0441.m1557040F040F040F040F("QQ^M[QWZTV", (char) (C0420.m1522046D046D() ^ 831682993), (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        Intrinsics.checkParameterIsNotNull(value, C0441.m1557040F040F040F040F("WCOYJ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0419.m1520046D046D046D() ^ 402053414), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        new Object[]{device, Integer.valueOf(requestId), descriptor, Boolean.valueOf(preparedWrite), Boolean.valueOf(responseNeeded), Integer.valueOf(offset), value};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onExecuteWrite(BluetoothDevice device, int requestId, boolean execute) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("dfxlgj", (char) (C0419.m1520046D046D046D() ^ 402053413), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        new Object[]{device, Integer.valueOf(requestId), Boolean.valueOf(execute)};
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onNotificationSent(BluetoothDevice device, int status) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("=P\n)!,", (char) (C0420.m1522046D046D() ^ 831682899), (char) (C0418.m1516046D046D046D() ^ 1672317575), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        GattErrors.gattStatusToMessage(status);
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onServiceAdded(int status, BluetoothGattService service) {
        Intrinsics.checkParameterIsNotNull(service, C0441.m1557040F040F040F040F(";,8;-&'", (char) (C0421.m1523046D046D046D046D() ^ (-2116079856)), (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        GattErrors.gattStatusToMessage(status);
    }
}
