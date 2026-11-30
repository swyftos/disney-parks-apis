package com.assaabloy.mobilekeys.api.ble;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.util.SparseArray;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import com.assaabloy.mobilekeys.api.util.InputValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import νεββρλνλοϕγώγθθ.κϐκϐϐκϐ;
import νεββρλνλοϕγώγθθ.κϐϐκϐϐϐ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ScanConfiguration extends κϐκϐϐκϐ implements κϐϐκϐϐϐ {
    private static final int THREE_BYTE_MAX_VALUE = 16777215;
    private final boolean allowBackgroundScanning;
    private BluetoothMode bluetoothMode;
    private boolean connectToReaderStopsScanning;
    private SparseArray<byte[]> defaultAdvertisementData;
    private ReaderConnectionParams readerConnectionParams;
    private ReaderScanningParams readerScanningParams;
    private final OpeningTriggerMediator rootOpeningTrigger;
    private RssiSensitivity rssiSensitivity;
    private ScanMode scanMode;
    private Map<Integer, UuidPair> serviceCodeUuids;
    private static final UUID LOCK_SERVICE_UUID_BASE = UUID.fromString("00009800-0000-1000-8000-00177A000000");
    private static final UUID LOCK_CHARACTERISTIC_UUID_BASE = UUID.fromString("0000AA00-0000-1000-8000-00177A000000");

    public static class Builder {
        private boolean allowBackgroundScanning;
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
            arrayList2.addAll(list);
            arrayList.addAll(Arrays.asList(numArr));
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
            arrayList2.addAll(Arrays.asList(openingTriggerArr));
            arrayList.addAll(Arrays.asList(numArr));
        }

        public ScanConfiguration build() {
            ScanConfiguration scanConfiguration = new ScanConfiguration(this.lockServiceCodes, this.rssiSensitivity, this.scanMode, this.supportedOpeningTriggers, this.readerConnectionParams, this.readerScanningParams, this.bluetoothMode, this.allowBackgroundScanning, this.connectStopsScanning);
            scanConfiguration.defaultAdvertisementData = this.defaultAdvertisementData;
            return scanConfiguration;
        }

        public Builder setAllowBackgroundScanning(boolean z) {
            this.allowBackgroundScanning = z;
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
    }

    ScanConfiguration(List<Integer> list, RssiSensitivity rssiSensitivity, ScanMode scanMode, List<OpeningTrigger> list2, ReaderConnectionParams readerConnectionParams, ReaderScanningParams readerScanningParams, BluetoothMode bluetoothMode, boolean z, boolean z2) {
        InputValidator.validateNotNull(list2, "supportedOpeningTriggers");
        InputValidator.validateNotNull(rssiSensitivity, "rssiSensitivity");
        InputValidator.validateNotNull(scanMode, "scanMode");
        setLockServiceCodes(list);
        this.rssiSensitivity = rssiSensitivity;
        this.scanMode = scanMode;
        OpeningTriggerMediator openingTriggerMediator = new OpeningTriggerMediator();
        this.rootOpeningTrigger = openingTriggerMediator;
        openingTriggerMediator.addAll(list2);
        this.readerConnectionParams = readerConnectionParams;
        this.readerScanningParams = readerScanningParams;
        this.bluetoothMode = bluetoothMode;
        this.allowBackgroundScanning = z;
        this.connectToReaderStopsScanning = z2;
    }

    private UUID constructCharacteristicUuid(int i) {
        UUID uuid = LOCK_CHARACTERISTIC_UUID_BASE;
        return new UUID(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits() | ((long) i));
    }

    private UUID constructServiceUuid(int i) {
        UUID uuid = LOCK_SERVICE_UUID_BASE;
        return new UUID(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits() | ((long) i));
    }

    private void setLockServiceCodes(List<Integer> list) {
        InputValidator.validateNotNull(list, "lockServiceCodes");
        InputValidator.validateNotEmpty(list, "lockServiceCodes");
        for (Integer num : list) {
            if (num.intValue() <= 0 || num.intValue() > THREE_BYTE_MAX_VALUE) {
                throw new IllegalArgumentException("Invalid lock service code: " + num);
            }
        }
        this.serviceCodeUuids = new HashMap();
        for (Integer num2 : list) {
            this.serviceCodeUuids.put(num2, new UuidPair(constructServiceUuid(num2.intValue()), constructCharacteristicUuid(num2.intValue())));
        }
    }

    public boolean allowBackgroundScanning() {
        return this.allowBackgroundScanning;
    }

    public BluetoothMode bluetoothMode() {
        return this.bluetoothMode;
    }

    public boolean connectingToReaderStopsScanning() {
        return this.connectToReaderStopsScanning;
    }

    public SparseArray<byte[]> defaultAdvertisementVendorData() {
        return this.defaultAdvertisementData;
    }

    public ReaderConnectionParams getReaderConnectionParams() {
        return this.readerConnectionParams;
    }

    public ReaderScanningParams getReaderScanningParams() {
        return this.readerScanningParams;
    }

    public OpeningTriggerMediator getRootOpeningTrigger() {
        return this.rootOpeningTrigger;
    }

    public Map<Integer, UuidPair> lockServiceCodeUuids() {
        return new HashMap(this.serviceCodeUuids);
    }

    public RssiSensitivity rssiSensitivity() {
        return this.rssiSensitivity;
    }

    public long scanCleanupInterval() {
        return this.readerScanningParams.getScanCleanupInterval();
    }

    public ScanFilter.Builder scanFilterBuilder() {
        return this.readerScanningParams.getScanFilterBuilder();
    }

    public ScanMode scanMode() {
        return this.scanMode;
    }

    public ScanSettings scanSettings() {
        return this.readerScanningParams.getScanSettings();
    }

    public long scanTimeout() {
        return this.readerScanningParams.getScanTimeout();
    }

    public void setBluetoothModeIfSupported(BluetoothMode bluetoothMode) {
        InputValidator.validateNotNull(bluetoothMode, "bluetoothMode");
        BluetoothMode bluetoothMode2 = this.bluetoothMode;
        if (bluetoothMode2 == bluetoothMode) {
            return;
        }
        this.bluetoothMode = bluetoothMode;
        НН041D041D041DН041D(bluetoothMode2, bluetoothMode);
    }

    public void setLockServiceCodes(int... iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        setLockServiceCodes(arrayList);
        Н041D041D041D041DН041D();
    }

    public void setRssiSensitivity(RssiSensitivity rssiSensitivity) {
        InputValidator.validateNotNull(rssiSensitivity, "rssiSensitivity");
        this.rssiSensitivity = rssiSensitivity;
    }

    public void setScanMode(ScanMode scanMode) {
        InputValidator.validateNotNull(scanMode, "scanMode");
        this.scanMode = scanMode;
        Н041D041D041D041DН041D();
    }
}
