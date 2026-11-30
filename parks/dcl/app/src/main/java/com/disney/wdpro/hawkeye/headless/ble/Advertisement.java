package com.disney.wdpro.hawkeye.headless.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;

/* JADX INFO: compiled from: Advertisement.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u001a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010!\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "", "Landroid/bluetooth/le/ScanResult;", OnBoardMetricsAnalyticsConstants.MUSTER_SCAN_RESULT, "<init>", "(Landroid/bluetooth/le/ScanResult;)V", "Ljava/util/UUID;", "uuid", "", "serviceData", "(Ljava/util/UUID;)[B", "", "toString", "()Ljava/lang/String;", "Landroid/bluetooth/le/ScanResult;", "", "isBonded", "Z", "()Z", "Landroid/bluetooth/BluetoothDevice;", "getBluetoothDevice$hawkeye_headless_ble_release", "()Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "getName", "name", "getAddress", MultipleAddresses.Address.ELEMENT, "", "getRssi", "()I", "rssi", "getTxPower", "()Ljava/lang/Integer;", "txPower", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Advertisement {

    @SuppressLint({"MissingPermission"})
    private final boolean isBonded;
    private final ScanResult scanResult;

    public Advertisement(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.scanResult = scanResult;
        this.isBonded = scanResult.getDevice().getBondState() == 12;
    }

    public final BluetoothDevice getBluetoothDevice$hawkeye_headless_ble_release() {
        BluetoothDevice device = this.scanResult.getDevice();
        Intrinsics.checkNotNullExpressionValue(device, "scanResult.device");
        return device;
    }

    @SuppressLint({"MissingPermission"})
    public final String getName() {
        return getBluetoothDevice$hawkeye_headless_ble_release().getName();
    }

    public final String getAddress() {
        String address = getBluetoothDevice$hawkeye_headless_ble_release().getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "bluetoothDevice.address");
        return address;
    }

    public final int getRssi() {
        return this.scanResult.getRssi();
    }

    public final Integer getTxPower() {
        ScanRecord scanRecord = this.scanResult.getScanRecord();
        if (scanRecord != null) {
            return Integer.valueOf(scanRecord.getTxPowerLevel());
        }
        return null;
    }

    public final byte[] serviceData(UUID uuid) {
        Map<ParcelUuid, byte[]> serviceData;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ScanRecord scanRecord = this.scanResult.getScanRecord();
        if (scanRecord == null || (serviceData = scanRecord.getServiceData()) == null) {
            return null;
        }
        return serviceData.get(new ParcelUuid(uuid));
    }

    /* JADX INFO: renamed from: isBonded, reason: from getter */
    public final boolean getIsBonded() {
        return this.isBonded;
    }

    public String toString() {
        return "Advertisement(name=" + getName() + ", bluetoothDevice=" + getBluetoothDevice$hawkeye_headless_ble_release() + ", rssi=" + getRssi() + ", txPower=" + getTxPower() + ')';
    }
}
