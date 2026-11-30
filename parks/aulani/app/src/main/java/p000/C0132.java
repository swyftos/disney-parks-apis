package p000;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰαΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0132 extends BluetoothGattCallback {

    /* JADX INFO: renamed from: й04390439й043904390439, reason: contains not printable characters */
    private static final Logger f51204390439043904390439 = LoggerFactory.getLogger((Class<?>) C0132.class);

    /* JADX INFO: renamed from: д043404340434д0434д, reason: contains not printable characters */
    private void m7610434043404340434(int i, String str) {
        if (i != 0) {
            if (f51204390439043904390439.isErrorEnabled()) {
                Integer.valueOf(i);
                GattErrors.gattStatusToMessage(i);
            }
            throw new C0192(C0441.m1557040F040F040F040F("&EQRIILU\u000bR\\`\u000f", (char) (C0420.m1522046D046D() ^ 831683033), (char) (C0420.m1522046D046D() ^ 831682951), (char) (C0420.m1522046D046D() ^ 831682816)) + str + C0441.m1557040F040F040F040F("d6(2023#![2#- V\u001d\u0016('Q\u0017\u0011\u0018\u001a\"\u001e\u0010I\u001c\u001c\b\u001a\u001a\u0017\\A", (char) (C0421.m1523046D046D046D046D() ^ (-2116079824)), (char) (C0418.m1516046D046D046D() ^ 1672317549), (char) (C0418.m1516046D046D046D() ^ 1672317493)) + i + C0441.m1557040F040F040F040F("]R", (char) (C0418.m1516046D046D046D() ^ 1672317664), (char) (C0421.m1523046D046D046D046D() ^ (-2116079871)), (char) (C0419.m1520046D046D046D() ^ 402053599)) + GattErrors.gattStatusToMessage(i) + C0441.m1557040F040F040F040F(" r\u0015|hK \u0004e|/\u007fvU*\u000fVg", (char) (C0421.m1523046D046D046D046D() ^ (-2116079786)), (char) (C0418.m1516046D046D046D() ^ 1672317461), (char) (C0418.m1516046D046D046D() ^ 1672317491)), false);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, bluetoothGattCharacteristic, GattErrors.gattStatusToMessage(i)};
        }
        m7610434043404340434(i, C0441.m1557040F040F040F040F("\u0003\u0001Txp\u0001no\u007fo{qzzngUgbd", (char) (C0419.m1520046D046D046D() ^ 402053514), (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0420.m1522046D046D() ^ 831682817)));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, HexUtils.toHex(bluetoothGattCharacteristic.getValue()), GattErrors.gattStatusToMessage(i)};
        }
        m7610434043404340434(i, C0441.m1557040F040F040F040F("NN$JDVFI[M[S^`VQFbZfX", (char) (C0420.m1522046D046D() ^ 831682902), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, GattErrors.connectionStateToString(i2), GattErrors.gattConnectionStatusToMessage(i)};
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, bluetoothGattDescriptor, GattErrors.gattStatusToMessage(i)};
        }
        m7610434043404340434(i, C0441.m1559040F040F040F("\u001f\u001dq\u0012\u001f\u000e\u001c\u0012\u0018\u001b\u0015\u0017u\b\u0003\u0005", (char) (C0420.m1522046D046D() ^ 831682896), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, bluetoothGattDescriptor, GattErrors.gattStatusToMessage(i)};
        }
        m7610434043404340434(i, C0441.m1559040F040F040F("US,LUDVL^a_aA[U_[", (char) (C0420.m1522046D046D() ^ 831682842), (char) (C0419.m1520046D046D046D() ^ 402053595)));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, Integer.valueOf(i), GattErrors.gattStatusToMessage(i2)};
        }
        m7610434043404340434(i2, C0441.m1559040F040F040F("kkKsuDjdrlkk", (char) (C0421.m1523046D046D046D046D() ^ (-2116079655)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (f51204390439043904390439.isTraceEnabled()) {
            new Object[]{bluetoothGatt, Integer.valueOf(i), GattErrors.gattStatusToMessage(i2)};
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            GattErrors.gattStatusToMessage(i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (f51204390439043904390439.isTraceEnabled()) {
            GattErrors.gattStatusToMessage(i);
        }
        m7610434043404340434(i, C0441.m1559040F040F040F("FF,?MRFADS%KVGT\\LZNN", (char) (C0419.m1520046D046D046D() ^ 402053532), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
    }
}
