package com.assaabloy.mobilekeys.api.ble;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.util.SparseArray;
import com.assaabloy.mobilekeys.api.ble.b.w;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface ScanConfiguration extends com.assaabloy.mobilekeys.api.ble.b.c.d.d {
    public static final Boolean DEFAULT_ATTEMPT_BLE = Boolean.TRUE;

    boolean allowBackgroundScanning();

    AttemptBlePredicate attemptBlePredicate();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    BluetoothMode bluetoothMode();

    boolean connectingToReaderStopsScanning();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    SparseArray<byte[]> defaultAdvertisementVendorData();

    BleHandover getBleHandover();

    ReaderConnectionParams getReaderConnectionParams();

    ReaderScanningParams getReaderScanningParams();

    OpeningTriggerMediator getRootOpeningTrigger();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    Map<Integer, UuidPair> lockServiceCodeUuids();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    RssiSensitivity rssiSensitivity();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    long scanCleanupInterval();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    ScanFilter.Builder scanFilterBuilder();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    ScanMode scanMode();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    ScanSettings scanSettings();

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.d
    long scanTimeout();

    void setBleHandover(BleHandover bleHandover);

    void setBluetoothModeIfSupported(BluetoothMode bluetoothMode);

    void setLockServiceCodes(int... iArr);

    void setRssiSensitivity(RssiSensitivity rssiSensitivity);

    void setScanMode(ScanMode scanMode);

    public static class Builder {
        private boolean allowBackgroundScanning;
        private AttemptBlePredicate attemptBlePredicate;
        private BleHandover bleHandover;
        private BluetoothMode bluetoothMode;
        private boolean connectStopsScanning;
        private final SparseArray<byte[]> defaultAdvertisementData;
        private final List<Integer> lockServiceCodes;
        private ReaderConnectionParams readerConnectionParams;
        private ReaderScanningParams readerScanningParams;
        private RssiSensitivity rssiSensitivity;
        private ScanMode scanMode;
        private final List<OpeningTrigger> supportedOpeningTriggers;

        public Builder(List<OpeningTrigger> list, Integer... numArr) {
            ArrayList arrayList = new ArrayList();
            this.lockServiceCodes = arrayList;
            this.rssiSensitivity = RssiSensitivity.NORMAL;
            ArrayList arrayList2 = new ArrayList();
            this.supportedOpeningTriggers = arrayList2;
            this.scanMode = ScanMode.OPTIMIZE_POWER_CONSUMPTION;
            this.readerConnectionParams = new ReaderConnectionParams();
            this.readerScanningParams = new ReaderScanningParams();
            this.defaultAdvertisementData = new SparseArray<>();
            this.bluetoothMode = BluetoothMode.CENTRAL;
            this.allowBackgroundScanning = false;
            this.connectStopsScanning = true;
            this.attemptBlePredicate = new AttemptBlePredicate() { // from class: com.assaabloy.mobilekeys.api.ble.f
                @Override // com.assaabloy.mobilekeys.api.ble.AttemptBlePredicate
                public final boolean attemptBle(Reader reader, OpeningType openingType) {
                    return ScanConfiguration.DEFAULT_ATTEMPT_BLE.booleanValue();
                }
            };
            arrayList2.addAll(list);
            arrayList.addAll(Arrays.asList(numArr));
        }

        public ScanConfiguration build() {
            return new w(this.lockServiceCodes, this.rssiSensitivity, this.scanMode, this.supportedOpeningTriggers, this.readerConnectionParams, this.readerScanningParams, this.bluetoothMode, this.allowBackgroundScanning, this.connectStopsScanning, this.attemptBlePredicate, this.defaultAdvertisementData, this.bleHandover);
        }

        public Builder setAllowBackgroundScanning(boolean z) {
            this.allowBackgroundScanning = z;
            return this;
        }

        public Builder setAttemptBlePredicate(AttemptBlePredicate attemptBlePredicate) {
            this.attemptBlePredicate = attemptBlePredicate;
            return this;
        }

        public Builder setBleHandover(BleHandover bleHandover) {
            this.bleHandover = bleHandover;
            return this;
        }

        public Builder setBluetoothModeIfSupported(BluetoothMode bluetoothMode) {
            this.bluetoothMode = bluetoothMode;
            return this;
        }

        public Builder setConnectingToReaderStopsScanning(boolean z) {
            this.connectStopsScanning = z;
            return this;
        }

        public Builder setDefaultAdvertisementVendorData(int i, byte[] bArr) {
            this.defaultAdvertisementData.append(i, bArr);
            return this;
        }

        public Builder setReaderConnectionParams(ReaderConnectionParams readerConnectionParams) {
            this.readerConnectionParams = readerConnectionParams;
            return this;
        }

        public Builder setReaderScanningParams(ReaderScanningParams readerScanningParams) {
            this.readerScanningParams = readerScanningParams;
            return this;
        }

        public Builder setRssiSensitivity(RssiSensitivity rssiSensitivity) {
            this.rssiSensitivity = rssiSensitivity;
            return this;
        }

        public Builder setScanMode(ScanMode scanMode) {
            this.scanMode = scanMode;
            return this;
        }

        public Builder(OpeningTrigger[] openingTriggerArr, Integer... numArr) {
            ArrayList arrayList = new ArrayList();
            this.lockServiceCodes = arrayList;
            this.rssiSensitivity = RssiSensitivity.NORMAL;
            ArrayList arrayList2 = new ArrayList();
            this.supportedOpeningTriggers = arrayList2;
            this.scanMode = ScanMode.OPTIMIZE_POWER_CONSUMPTION;
            this.readerConnectionParams = new ReaderConnectionParams();
            this.readerScanningParams = new ReaderScanningParams();
            this.defaultAdvertisementData = new SparseArray<>();
            this.bluetoothMode = BluetoothMode.CENTRAL;
            this.allowBackgroundScanning = false;
            this.connectStopsScanning = true;
            this.attemptBlePredicate = new AttemptBlePredicate() { // from class: com.assaabloy.mobilekeys.api.ble.f
                @Override // com.assaabloy.mobilekeys.api.ble.AttemptBlePredicate
                public final boolean attemptBle(Reader reader, OpeningType openingType) {
                    return ScanConfiguration.DEFAULT_ATTEMPT_BLE.booleanValue();
                }
            };
            arrayList2.addAll(Arrays.asList(openingTriggerArr));
            arrayList.addAll(Arrays.asList(numArr));
        }
    }
}
