package com.disney.wdpro.hawkeye.headless.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\rR\u0011\u0010\u001b\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\"\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/a;", StringUtils.EMPTY, "Landroid/bluetooth/le/ScanResult;", "scanResult", "<init>", "(Landroid/bluetooth/le/ScanResult;)V", "Ljava/util/UUID;", "uuid", StringUtils.EMPTY, "g", "(Ljava/util/UUID;)[B", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "Landroid/bluetooth/le/ScanResult;", StringUtils.EMPTY, "isBonded", "Z", "f", "()Z", "Landroid/bluetooth/BluetoothDevice;", "b", "()Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "c", "name", "a", "address", StringUtils.EMPTY, "d", "()I", "rssi", "e", "()Ljava/lang/Integer;", "txPower", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdvertisement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Advertisement.kt\ncom/disney/wdpro/hawkeye/headless/ble/Advertisement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1563#2:52\n1634#2,3:53\n1#3:56\n*S KotlinDebug\n*F\n+ 1 Advertisement.kt\ncom/disney/wdpro/hawkeye/headless/ble/Advertisement\n*L\n30#1:52\n30#1:53,3\n*E\n"})
public final class Advertisement {

    @SuppressLint({"MissingPermission"})
    private final boolean isBonded;

    @NotNull
    private final ScanResult scanResult;

    public Advertisement(@NotNull ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.scanResult = scanResult;
        this.isBonded = scanResult.getDevice().getBondState() == 12;
    }

    @NotNull
    public final String a() {
        String address = b().getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        return address;
    }

    @NotNull
    public final BluetoothDevice b() {
        BluetoothDevice device = this.scanResult.getDevice();
        Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
        return device;
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public final String c() {
        return b().getName();
    }

    public final int d() {
        return this.scanResult.getRssi();
    }

    @Nullable
    public final Integer e() {
        ScanRecord scanRecord = this.scanResult.getScanRecord();
        if (scanRecord != null) {
            return Integer.valueOf(scanRecord.getTxPowerLevel());
        }
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsBonded() {
        return this.isBonded;
    }

    @Nullable
    public final byte[] g(@NotNull UUID uuid) {
        Map<ParcelUuid, byte[]> serviceData;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ScanRecord scanRecord = this.scanResult.getScanRecord();
        if (scanRecord == null || (serviceData = scanRecord.getServiceData()) == null) {
            return null;
        }
        return serviceData.get(new ParcelUuid(uuid));
    }

    @NotNull
    public String toString() {
        return "Advertisement(name=" + c() + ", bluetoothDevice=" + b() + ", rssi=" + d() + ", txPower=" + e() + ")";
    }
}
